package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_resources")
data class UserResourceEntity(
  @PrimaryKey val id: String,
  val cityCode: String,
  val name: String,
  val categoryKey: String,
  val address: String,
  val hoursAndInfo: String,
  val phone: String,
  val createdAtMs: Long = System.currentTimeMillis(),
)

@Entity(tableName = "resource_votes")
data class ResourceVoteEntity(
  @PrimaryKey val resourceId: String,
  val voteValue: Int, // 1 = UP, -1 = DOWN, 0 = NONE
)

@Entity(tableName = "user_homeys")
data class UserHomeyEntity(
  @PrimaryKey val id: String,
  val cityCode: String,
  val name: String,
  val skillsCsv: String,
  val quote: String,
  val neighborhood: String,
  val createdAtMs: Long = System.currentTimeMillis(),
)

@Entity(tableName = "user_events")
data class UserEventEntity(
  @PrimaryKey val id: String,
  val cityCode: String,
  val title: String,
  val whenAndWhere: String,
  val details: String,
  val createdAtMs: Long = System.currentTimeMillis(),
)

@Entity(tableName = "event_rsvps")
data class EventRsvpEntity(
  @PrimaryKey val eventId: String,
  val isGoing: Boolean,
)

@Entity(tableName = "peer_chat_messages")
data class PeerChatMessageEntity(
  @PrimaryKey(autoGenerate = true) val id: Long = 0,
  val homeyId: String,
  val isFromUser: Boolean,
  val text: String,
  val timestampMs: Long = System.currentTimeMillis(),
)
