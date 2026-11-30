package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import com.example.model.AmbientVibe
import kotlin.math.PI
import kotlin.math.sin
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

/**
 * Offline zero-data ambient chord synthesizer using Android AudioTrack.
 * Produces warm sine/triangle chord pads directly in memory with zero network access.
 */
class AmbientMusicEngine {

  private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
  private var playbackJob: Job? = null

  @Volatile private var currentVibe: AmbientVibe = AmbientVibe.HORIZON
  @Volatile private var currentVolume: Float = 0.4f
  @Volatile private var isPlaying: Boolean = false

  private val chordsHorizon =
    listOf(
      doubleArrayOf(174.61, 220.00, 261.63, 329.63),
      doubleArrayOf(130.81, 196.00, 261.63, 293.66),
      doubleArrayOf(196.00, 246.94, 293.66, 329.63),
      doubleArrayOf(220.00, 261.63, 329.63, 392.00),
    )

  private val chordsPeace =
    listOf(
      doubleArrayOf(146.83, 220.00, 261.63, 329.63),
      doubleArrayOf(116.54, 174.61, 220.00, 293.66),
      doubleArrayOf(174.61, 220.00, 261.63, 329.63),
      doubleArrayOf(130.81, 196.00, 220.00, 293.66),
    )

  private val chordsSunrise =
    listOf(
      doubleArrayOf(130.81, 196.00, 246.94, 329.63),
      doubleArrayOf(196.00, 246.94, 293.66, 329.63),
      doubleArrayOf(220.00, 261.63, 329.63, 392.00),
      doubleArrayOf(174.61, 220.00, 261.63, 329.63),
    )

  fun start(vibe: AmbientVibe, volume: Float) {
    currentVibe = vibe
    currentVolume = volume.coerceIn(0.02f, 1.0f)
    if (isPlaying) return
    isPlaying = true
    launchAudioLoop()
  }

  fun stop() {
    isPlaying = false
    playbackJob?.cancel()
    playbackJob = null
  }

  fun setVibe(vibe: AmbientVibe) {
    currentVibe = vibe
    if (isPlaying) {
      playbackJob?.cancel()
      launchAudioLoop()
    }
  }

  fun setVolume(volume: Float) {
    currentVolume = volume.coerceIn(0.02f, 1.0f)
  }

  fun release() {
    stop()
    scope.cancel()
  }

  private fun launchAudioLoop() {
    playbackJob =
      scope.launch {
        val sampleRate = 22050
        val minBuf =
          AudioTrack.getMinBufferSize(
            sampleRate,
            AudioFormat.CHANNEL_OUT_MONO,
            AudioFormat.ENCODING_PCM_16BIT,
          )
        val bufferSize = maxOf(minBuf, sampleRate / 2)
        val track =
          try {
            AudioTrack.Builder()
              .setAudioAttributes(
                AudioAttributes.Builder()
                  .setUsage(AudioAttributes.USAGE_MEDIA)
                  .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                  .build()
              )
              .setAudioFormat(
                AudioFormat.Builder()
                  .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                  .setSampleRate(sampleRate)
                  .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                  .build()
              )
              .setBufferSizeInBytes(bufferSize)
              .setTransferMode(AudioTrack.MODE_STREAM)
              .build()
          } catch (_: Throwable) {
            return@launch
          }

        try {
          track.play()
          val chunkFrames = 1024
          val pcm = ShortArray(chunkFrames)
          var chordIdx = 0
          var frameInChord = 0L

          while (isActive && isPlaying) {
            val vibe = currentVibe
            val chords =
              when (vibe) {
                AmbientVibe.HORIZON -> chordsHorizon
                AmbientVibe.PEACE -> chordsPeace
                AmbientVibe.SUNRISE -> chordsSunrise
              }
            val chordSec =
              when (vibe) {
                AmbientVibe.HORIZON -> 3.6
                AmbientVibe.PEACE -> 4.2
                AmbientVibe.SUNRISE -> 3.2
              }
            val totalFrames = (sampleRate * chordSec).toLong()
            val notes = chords[chordIdx % chords.size]
            val vol = currentVolume * 0.25f

            for (i in 0 until chunkFrames) {
              val tSec = frameInChord.toDouble() / sampleRate.toDouble()
              val progress = frameInChord.toDouble() / totalFrames.toDouble()
              // Smooth fade-in and fade-out envelope per chord
              val env =
                when {
                  progress < 0.22 -> progress / 0.22
                  progress > 0.72 -> ((1.0 - progress) / 0.28).coerceAtLeast(0.0)
                  else -> 1.0
                }
              var mix = 0.0
              for (nIdx in notes.indices) {
                val freq = notes[nIdx]
                val phase = 2.0 * PI * freq * tSec
                // Gentle warm bass fundamental + pure sine upper voices
                val voice =
                  if (nIdx == 0) {
                    (sin(phase) * 0.8 + sin(phase * 2.0) * 0.12)
                  } else {
                    sin(phase)
                  }
                mix += voice
              }
              val sample = (mix / notes.size) * env * vol * Short.MAX_VALUE
              pcm[i] = sample.toInt().coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()

              frameInChord++
              if (frameInChord >= totalFrames) {
                frameInChord = 0L
                chordIdx = (chordIdx + 1) % chords.size
                break
              }
            }
            track.write(pcm, 0, chunkFrames)
          }
        } catch (_: Throwable) {
          // Graceful no-op if audio device is unavailable (e.g. Robolectric JVM)
        } finally {
          try {
            track.stop()
          } catch (_: Throwable) {}
          try {
            track.release()
          } catch (_: Throwable) {}
        }
      }
  }
}
