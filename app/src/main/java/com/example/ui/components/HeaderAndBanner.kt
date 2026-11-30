package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.Handshake
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AppCopy
import com.example.model.AmbientVibe
import com.example.model.AppLanguage
import com.example.model.CityId
import com.example.model.CityMetadata
import com.example.model.UpliftQuote
import com.example.ui.theme.HeaderNavyBottom
import com.example.ui.theme.HeaderNavyTop
import com.example.ui.theme.HomeyTheme
import com.example.ui.theme.OrangeBright
import com.example.ui.theme.OrangePrimaryLight
import com.example.ui.theme.OrangeSoftTextDark

@Composable
fun HomeyTopHeader(
  selectedCity: CityId,
  language: AppLanguage,
  isDarkTheme: Boolean,
  copy: AppCopy,
  onSelectCity: (CityId) -> Unit,
  onToggleLanguage: () -> Unit,
  onToggleTheme: () -> Unit,
) {
  var cityMenuOpen by remember { mutableStateOf(false) }
  val listState = rememberLazyListState()

  LaunchedEffect(selectedCity) {
    val idx = CityId.entries.indexOf(selectedCity)
    if (idx >= 0) {
      listState.animateScrollToItem(idx)
    }
  }

  Column(
    modifier =
      Modifier.fillMaxWidth()
        .background(Brush.linearGradient(listOf(HeaderNavyTop, HeaderNavyBottom)))
        .statusBarsPadding()
        .padding(horizontal = 16.dp, vertical = 12.dp)
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween,
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.weight(1f),
      ) {
        Box(
          modifier =
            Modifier.size(38.dp)
              .clip(RoundedCornerShape(11.dp))
              .background(Brush.linearGradient(listOf(OrangeBright, OrangePrimaryLight))),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = Icons.Filled.Handshake,
            contentDescription = "Hook Me Up Homey logo",
            tint = Color.White,
            modifier = Modifier.size(22.dp),
          )
        }
        Spacer(modifier = Modifier.width(10.dp))
        Column {
          Text(
            text = "Hook Me Up Homey",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.ExtraBold,
            color = Color.White,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
          Text(
            text = "${copy.subtitle} • ${copy.offlineBadge}",
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFF94A3B8),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
      }

      Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
        HeaderPillButton(
          onClick = onToggleLanguage,
          testTag = "lang_toggle_button",
          content = {
            Icon(
              imageVector = Icons.Filled.Translate,
              contentDescription = "Switch language",
              tint = Color.White,
              modifier = Modifier.size(14.dp),
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = copy.langToggleLabel,
              style = MaterialTheme.typography.labelMedium,
              color = Color.White,
              fontWeight = FontWeight.Bold,
            )
          },
        )
        HeaderPillButton(
          onClick = onToggleTheme,
          testTag = "theme_toggle_button",
          content = {
            Icon(
              imageVector = if (isDarkTheme) Icons.Filled.LightMode else Icons.Filled.DarkMode,
              contentDescription = if (isDarkTheme) "Switch to light mode" else "Switch to dark mode",
              tint = Color(0xFFFDBA74),
              modifier = Modifier.size(16.dp),
            )
          },
        )
      }
    }

    Spacer(modifier = Modifier.height(10.dp))

    Box(modifier = Modifier.fillMaxWidth()) {
      Surface(
        onClick = { cityMenuOpen = true },
        shape = RoundedCornerShape(10.dp),
        color = Color(0x1AFFFFFF),
        border = BorderStroke(1.dp, Color(0x29FFFFFF)),
        modifier = Modifier.fillMaxWidth().testTag("city_dropdown_button"),
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Filled.LocationOn,
              contentDescription = "Selected city",
              tint = OrangeBright,
              modifier = Modifier.size(16.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = selectedCity.dropdownLabel,
              style = MaterialTheme.typography.labelLarge,
              color = Color.White,
            )
          }
          Icon(
            imageVector = Icons.Filled.ArrowDropDown,
            contentDescription = "Open city list",
            tint = Color(0xFFCBD5E1),
          )
        }
      }

      DropdownMenu(
        expanded = cityMenuOpen,
        onDismissRequest = { cityMenuOpen = false },
      ) {
        CityId.entries.forEach { city ->
          DropdownMenuItem(
            text = { Text(city.dropdownLabel) },
            onClick = {
              cityMenuOpen = false
              onSelectCity(city)
            },
          )
        }
      }
    }

    Spacer(modifier = Modifier.height(8.dp))

    LazyRow(
      state = listState,
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      contentPadding = PaddingValues(end = 8.dp),
    ) {
      items(CityId.entries, key = { it.code }) { city ->
        val selected = city == selectedCity
        val bg by
          animateColorAsState(
            targetValue = if (selected) HomeyTheme.colors.primary else Color(0x12FFFFFF),
            label = "cityPillBg",
          )
        Surface(
          onClick = { onSelectCity(city) },
          shape = CircleShape,
          color = bg,
          border =
            BorderStroke(
              1.dp,
              if (selected) HomeyTheme.colors.primary else Color(0x24FFFFFF),
            ),
          modifier = Modifier.testTag("city_pill_${city.code}"),
        ) {
          Text(
            text = city.displayLabel(language),
            style = MaterialTheme.typography.labelMedium,
            color = if (selected) Color.White else Color(0xFFCBD5E1),
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
          )
        }
      }
    }
  }
}

@Composable
private fun HeaderPillButton(
  onClick: () -> Unit,
  testTag: String,
  content: @Composable () -> Unit,
) {
  Surface(
    onClick = onClick,
    shape = CircleShape,
    color = Color(0x18FFFFFF),
    border = BorderStroke(1.dp, Color(0x33FFFFFF)),
    modifier = Modifier.minimumInteractiveComponentSize().testTag(testTag),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      content()
    }
  }
}

@Composable
fun DailyUpliftCard(
  quote: UpliftQuote,
  language: AppLanguage,
  copy: AppCopy,
  onNextQuote: () -> Unit,
  onOpenFullscreen: () -> Unit,
) {
  val quoteText = if (language == AppLanguage.ES) quote.textEs else quote.textEn
  val authorText = if (language == AppLanguage.ES) quote.authorEs else quote.authorEn

  Box(
    modifier =
      Modifier.fillMaxWidth()
        .clip(RoundedCornerShape(16.dp))
        .border(1.dp, Color(0x24FFFFFF), RoundedCornerShape(16.dp))
  ) {
    Image(
      painter = painterResource(id = R.drawable.img_uplift_bg),
      contentDescription = "Daily uplift sunrise backdrop",
      contentScale = ContentScale.Crop,
      modifier = Modifier.matchParentSize(),
    )
    Box(
      modifier =
        Modifier.matchParentSize()
          .background(
            Brush.verticalGradient(
              listOf(Color(0xB8090D16), Color(0xCC0F172A), Color(0xDE090D16))
            )
          )
    )
    Column(modifier = Modifier.padding(14.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Text(
          text = copy.quoteBannerTitle.uppercase(),
          style = MaterialTheme.typography.labelSmall,
          color = OrangeSoftTextDark,
          fontWeight = FontWeight.ExtraBold,
          modifier = Modifier.weight(1f),
        )
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
          SmallOverlayButton(
            label = copy.quoteNext,
            icon = Icons.Filled.Refresh,
            testTag = "quote_next_button",
            onClick = onNextQuote,
          )
          SmallOverlayButton(
            label = copy.quoteFullscreen,
            icon = Icons.Filled.Fullscreen,
            testTag = "quote_fullscreen_button",
            onClick = onOpenFullscreen,
          )
        }
      }
      Spacer(modifier = Modifier.height(8.dp))
      Text(
        text = "\"$quoteText\"",
        style = MaterialTheme.typography.bodyLarge,
        fontWeight = FontWeight.SemiBold,
        color = Color.White,
      )
      Spacer(modifier = Modifier.height(6.dp))
      Text(
        text = authorText,
        style = MaterialTheme.typography.bodySmall,
        fontStyle = FontStyle.Italic,
        color = Color(0xFFCBD5E1),
      )
    }
  }
}

@Composable
private fun SmallOverlayButton(
  label: String,
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  testTag: String,
  onClick: () -> Unit,
) {
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(8.dp),
    color = Color(0x24FFFFFF),
    border = BorderStroke(1.dp, Color(0x38FFFFFF)),
    modifier = Modifier.testTag(testTag),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Icon(
        imageVector = icon,
        contentDescription = label,
        tint = Color.White,
        modifier = Modifier.size(13.dp),
      )
      Spacer(modifier = Modifier.width(4.dp))
      Text(
        text = label,
        style = MaterialTheme.typography.labelSmall,
        color = Color.White,
        fontWeight = FontWeight.Bold,
      )
    }
  }
}

@Composable
fun AmbientMusicBar(
  isPlaying: Boolean,
  vibe: AmbientVibe,
  volume: Float,
  copy: AppCopy,
  onTogglePlay: () -> Unit,
  onSelectVibe: (AmbientVibe) -> Unit,
  onVolumeChange: (Float) -> Unit,
) {
  val colors = HomeyTheme.colors
  var vibeMenuOpen by remember { mutableStateOf(false) }

  Surface(
    shape = RoundedCornerShape(14.dp),
    color = colors.card,
    border = BorderStroke(1.dp, colors.border),
    tonalElevation = 2.dp,
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.weight(1f),
        ) {
          Box(
            modifier =
              Modifier.size(40.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(
                  Brush.linearGradient(
                    if (isPlaying) listOf(colors.teal, colors.tealDeep)
                    else listOf(colors.primary, colors.primaryDeep)
                  )
                )
                .clickable(onClick = onTogglePlay)
                .testTag("music_play_button"),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
              contentDescription = if (isPlaying) "Pause ambient music" else "Play ambient music",
              tint = Color.White,
            )
          }
          Spacer(modifier = Modifier.width(10.dp))
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text =
                if (isPlaying) "${copy.musicPlayingPrefix} ${copy.vibeName(vibe)}"
                else copy.musicIdle,
              style = MaterialTheme.typography.labelLarge,
              color = colors.text,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
            Text(
              text = copy.musicSub,
              style = MaterialTheme.typography.bodySmall,
              color = colors.muted,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
          }
        }

        Spacer(modifier = Modifier.width(8.dp))

        Box {
          Surface(
            onClick = { vibeMenuOpen = true },
            shape = RoundedCornerShape(8.dp),
            color = colors.elevated,
            border = BorderStroke(1.dp, colors.border),
            modifier = Modifier.testTag("music_vibe_button"),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = copy.vibeName(vibe),
                style = MaterialTheme.typography.labelMedium,
                color = colors.text,
              )
              Icon(
                imageVector = Icons.Filled.ArrowDropDown,
                contentDescription = "Select music vibe",
                tint = colors.muted,
                modifier = Modifier.size(16.dp),
              )
            }
          }

          DropdownMenu(expanded = vibeMenuOpen, onDismissRequest = { vibeMenuOpen = false }) {
            AmbientVibe.entries.forEach { option ->
              DropdownMenuItem(
                text = { Text(copy.vibeName(option)) },
                onClick = {
                  vibeMenuOpen = false
                  onSelectVibe(option)
                },
              )
            }
          }
        }
      }

      if (isPlaying) {
        Spacer(modifier = Modifier.height(4.dp))
        Slider(
          value = volume,
          onValueChange = onVolumeChange,
          valueRange = 0.05f..1.0f,
          colors =
            SliderDefaults.colors(
              thumbColor = colors.teal,
              activeTrackColor = colors.teal,
            ),
          modifier = Modifier.fillMaxWidth().height(28.dp).testTag("music_volume_slider"),
        )
      }
    }
  }
}

@Composable
fun SosQuickBar(
  cityMetadata: CityMetadata,
  language: AppLanguage,
) {
  val colors = HomeyTheme.colors
  val context = LocalContext.current
  val prompt = if (language == AppLanguage.ES) cityMetadata.sosPromptEs else cityMetadata.sosPromptEn
  val action = if (language == AppLanguage.ES) cityMetadata.sosActionEs else cityMetadata.sosActionEn

  Surface(
    shape = RoundedCornerShape(12.dp),
    color = colors.crisisSoftBg,
    border = BorderStroke(1.dp, colors.crisis.copy(alpha = 0.35f)),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween,
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.weight(1f),
      ) {
        Icon(
          imageVector = Icons.Filled.Warning,
          contentDescription = "Urgent helpline",
          tint = colors.crisis,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = prompt,
          style = MaterialTheme.typography.bodySmall,
          fontWeight = FontWeight.SemiBold,
          color = colors.crisisSoftText,
        )
      }
      Spacer(modifier = Modifier.width(8.dp))
      Surface(
        onClick = { launchPhoneDialer(context, cityMetadata.sosNumber) },
        shape = RoundedCornerShape(8.dp),
        color = colors.crisis,
        modifier = Modifier.minimumInteractiveComponentSize().testTag("sos_call_button"),
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 11.dp, vertical = 8.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Icon(
            imageVector = Icons.Filled.Phone,
            contentDescription = action,
            tint = Color.White,
            modifier = Modifier.size(14.dp),
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text(
            text = action,
            style = MaterialTheme.typography.labelMedium,
            color = Color.White,
            fontWeight = FontWeight.ExtraBold,
          )
        }
      }
    }
  }
}
