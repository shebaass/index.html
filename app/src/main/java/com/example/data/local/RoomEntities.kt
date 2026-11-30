package com.example.data.local

data class UserResourceEntity(
  val id: String,
  val cityCode: String,
  val name: String,
  val categoryKey: String,
  val address: String,
  val hoursAndInfo: String,
  val phone: String,
  val createdAtMs: Long = System.currentTimeMillis(),
)

data class ResourceVoteEntity(
  val resourceId: String,
  val voteValue: Int, // 1 = UP, -1 = DOWN, 0 = NONE
)

data class UserHomeyEntity(
  val id: String,
  val cityCode: String,
  val name: String,
  val skillsCsv: String,
  val quote: String,
  val neighborhood: String,
  val createdAtMs: Long = System.currentTimeMillis(),
)

data class UserEventEntity(
  val id: String,
  val cityCode: String,
  val title: String,
  val whenAndWhere: String,
  val details: String,
  val createdAtMs: Long = System.currentTimeMillis(),
)

data class EventRsvpEntity(
  val eventId: String,
  val isGoing: Boolean,
)

data class PeerChatMessageEntity(
  val id: Long = 0,
  val homeyId: String,
  val isFromUser: Boolean,
  val text: String,
  val timestampMs: Long = System.currentTimeMillis(),
)
