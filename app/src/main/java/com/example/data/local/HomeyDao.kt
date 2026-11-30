package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface HomeyDao {
  @Query("SELECT * FROM user_resources ORDER BY createdAtMs DESC")
  fun observeUserResources(): Flow<List<UserResourceEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertUserResource(entity: UserResourceEntity)

  @Query("SELECT * FROM resource_votes")
  fun observeVotes(): Flow<List<ResourceVoteEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertVote(entity: ResourceVoteEntity)

  @Query("SELECT * FROM user_homeys ORDER BY createdAtMs DESC")
  fun observeUserHomeys(): Flow<List<UserHomeyEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertUserHomey(entity: UserHomeyEntity)

  @Query("SELECT * FROM user_events ORDER BY createdAtMs DESC")
  fun observeUserEvents(): Flow<List<UserEventEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertUserEvent(entity: UserEventEntity)

  @Query("SELECT * FROM event_rsvps")
  fun observeEventRsvps(): Flow<List<EventRsvpEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertEventRsvp(entity: EventRsvpEntity)

  @Query("SELECT * FROM peer_chat_messages WHERE homeyId = :homeyId ORDER BY timestampMs ASC, id ASC")
  fun observeChatForHomey(homeyId: String): Flow<List<PeerChatMessageEntity>>

  @Query("SELECT COUNT(*) FROM peer_chat_messages WHERE homeyId = :homeyId")
  suspend fun countMessagesForHomey(homeyId: String): Int

  @Query("SELECT COUNT(*) FROM peer_chat_messages WHERE homeyId = :homeyId AND isFromUser = 0")
  suspend fun countBotMessagesForHomey(homeyId: String): Int

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertChatMessage(entity: PeerChatMessageEntity)
}
