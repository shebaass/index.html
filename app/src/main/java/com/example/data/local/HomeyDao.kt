package com.example.data.local

import kotlinx.coroutines.flow.Flow

interface HomeyDao {
  fun observeUserResources(): Flow<List<UserResourceEntity>>

  suspend fun insertUserResource(entity: UserResourceEntity)

  fun observeVotes(): Flow<List<ResourceVoteEntity>>

  suspend fun upsertVote(entity: ResourceVoteEntity)

  fun observeUserHomeys(): Flow<List<UserHomeyEntity>>

  suspend fun insertUserHomey(entity: UserHomeyEntity)

  fun observeUserEvents(): Flow<List<UserEventEntity>>

  suspend fun insertUserEvent(entity: UserEventEntity)

  fun observeEventRsvps(): Flow<List<EventRsvpEntity>>

  suspend fun upsertEventRsvp(entity: EventRsvpEntity)

  fun observeChatForHomey(homeyId: String): Flow<List<PeerChatMessageEntity>>

  suspend fun countMessagesForHomey(homeyId: String): Int

  suspend fun countBotMessagesForHomey(homeyId: String): Int

  suspend fun insertChatMessage(entity: PeerChatMessageEntity)
}
