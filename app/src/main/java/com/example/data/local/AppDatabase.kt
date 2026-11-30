package com.example.data.local

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class AppDatabase private constructor(context: Context) :
  SQLiteOpenHelper(context.applicationContext, DB_NAME, null, DB_VERSION) {

  private val daoInstance: HomeyDao by lazy { SqliteHomeyDao(this) }

  fun homeyDao(): HomeyDao = daoInstance

  override fun onCreate(db: SQLiteDatabase) {
    db.execSQL(
      """
      CREATE TABLE IF NOT EXISTS user_resources (
        id TEXT PRIMARY KEY NOT NULL,
        cityCode TEXT NOT NULL,
        name TEXT NOT NULL,
        categoryKey TEXT NOT NULL,
        address TEXT NOT NULL,
        hoursAndInfo TEXT NOT NULL,
        phone TEXT NOT NULL,
        createdAtMs INTEGER NOT NULL
      )
      """.trimIndent()
    )
    db.execSQL(
      """
      CREATE TABLE IF NOT EXISTS resource_votes (
        resourceId TEXT PRIMARY KEY NOT NULL,
        voteValue INTEGER NOT NULL
      )
      """.trimIndent()
    )
    db.execSQL(
      """
      CREATE TABLE IF NOT EXISTS user_homeys (
        id TEXT PRIMARY KEY NOT NULL,
        cityCode TEXT NOT NULL,
        name TEXT NOT NULL,
        skillsCsv TEXT NOT NULL,
        quote TEXT NOT NULL,
        neighborhood TEXT NOT NULL,
        createdAtMs INTEGER NOT NULL
      )
      """.trimIndent()
    )
    db.execSQL(
      """
      CREATE TABLE IF NOT EXISTS user_events (
        id TEXT PRIMARY KEY NOT NULL,
        cityCode TEXT NOT NULL,
        title TEXT NOT NULL,
        whenAndWhere TEXT NOT NULL,
        details TEXT NOT NULL,
        createdAtMs INTEGER NOT NULL
      )
      """.trimIndent()
    )
    db.execSQL(
      """
      CREATE TABLE IF NOT EXISTS event_rsvps (
        eventId TEXT PRIMARY KEY NOT NULL,
        isGoing INTEGER NOT NULL
      )
      """.trimIndent()
    )
    db.execSQL(
      """
      CREATE TABLE IF NOT EXISTS peer_chat_messages (
        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
        homeyId TEXT NOT NULL,
        isFromUser INTEGER NOT NULL,
        text TEXT NOT NULL,
        timestampMs INTEGER NOT NULL
      )
      """.trimIndent()
    )
  }

  override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
    onCreate(db)
  }

  companion object {
    private const val DB_NAME = "homey_offline.db"
    private const val DB_VERSION = 1

    @Volatile private var INSTANCE: AppDatabase? = null

    fun getInstance(context: Context): AppDatabase =
      INSTANCE
        ?: synchronized(this) {
          INSTANCE ?: AppDatabase(context).also { INSTANCE = it }
        }
  }
}

private class SqliteHomeyDao(private val helper: AppDatabase) : HomeyDao {

  private val resourcesTick = MutableStateFlow(0L)
  private val votesTick = MutableStateFlow(0L)
  private val homeysTick = MutableStateFlow(0L)
  private val eventsTick = MutableStateFlow(0L)
  private val rsvpsTick = MutableStateFlow(0L)
  private val chatTick = MutableStateFlow(0L)

  override fun observeUserResources(): Flow<List<UserResourceEntity>> =
    resourcesTick.map { withContext(Dispatchers.IO) { queryUserResources() } }

  override suspend fun insertUserResource(entity: UserResourceEntity) {
    withContext(Dispatchers.IO) {
      val cv =
        ContentValues().apply {
          put("id", entity.id)
          put("cityCode", entity.cityCode)
          put("name", entity.name)
          put("categoryKey", entity.categoryKey)
          put("address", entity.address)
          put("hoursAndInfo", entity.hoursAndInfo)
          put("phone", entity.phone)
          put("createdAtMs", entity.createdAtMs)
        }
      helper.writableDatabase.insertWithOnConflict(
        "user_resources",
        null,
        cv,
        SQLiteDatabase.CONFLICT_REPLACE,
      )
    }
    resourcesTick.value++
  }

  override fun observeVotes(): Flow<List<ResourceVoteEntity>> =
    votesTick.map { withContext(Dispatchers.IO) { queryVotes() } }

  override suspend fun upsertVote(entity: ResourceVoteEntity) {
    withContext(Dispatchers.IO) {
      val cv =
        ContentValues().apply {
          put("resourceId", entity.resourceId)
          put("voteValue", entity.voteValue)
        }
      helper.writableDatabase.insertWithOnConflict(
        "resource_votes",
        null,
        cv,
        SQLiteDatabase.CONFLICT_REPLACE,
      )
    }
    votesTick.value++
  }

  override fun observeUserHomeys(): Flow<List<UserHomeyEntity>> =
    homeysTick.map { withContext(Dispatchers.IO) { queryUserHomeys() } }

  override suspend fun insertUserHomey(entity: UserHomeyEntity) {
    withContext(Dispatchers.IO) {
      val cv =
        ContentValues().apply {
          put("id", entity.id)
          put("cityCode", entity.cityCode)
          put("name", entity.name)
          put("skillsCsv", entity.skillsCsv)
          put("quote", entity.quote)
          put("neighborhood", entity.neighborhood)
          put("createdAtMs", entity.createdAtMs)
        }
      helper.writableDatabase.insertWithOnConflict(
        "user_homeys",
        null,
        cv,
        SQLiteDatabase.CONFLICT_REPLACE,
      )
    }
    homeysTick.value++
  }

  override fun observeUserEvents(): Flow<List<UserEventEntity>> =
    eventsTick.map { withContext(Dispatchers.IO) { queryUserEvents() } }

  override suspend fun insertUserEvent(entity: UserEventEntity) {
    withContext(Dispatchers.IO) {
      val cv =
        ContentValues().apply {
          put("id", entity.id)
          put("cityCode", entity.cityCode)
          put("title", entity.title)
          put("whenAndWhere", entity.whenAndWhere)
          put("details", entity.details)
          put("createdAtMs", entity.createdAtMs)
        }
      helper.writableDatabase.insertWithOnConflict(
        "user_events",
        null,
        cv,
        SQLiteDatabase.CONFLICT_REPLACE,
      )
    }
    eventsTick.value++
  }

  override fun observeEventRsvps(): Flow<List<EventRsvpEntity>> =
    rsvpsTick.map { withContext(Dispatchers.IO) { queryEventRsvps() } }

  override suspend fun upsertEventRsvp(entity: EventRsvpEntity) {
    withContext(Dispatchers.IO) {
      val cv =
        ContentValues().apply {
          put("eventId", entity.eventId)
          put("isGoing", if (entity.isGoing) 1 else 0)
        }
      helper.writableDatabase.insertWithOnConflict(
        "event_rsvps",
        null,
        cv,
        SQLiteDatabase.CONFLICT_REPLACE,
      )
    }
    rsvpsTick.value++
  }

  override fun observeChatForHomey(homeyId: String): Flow<List<PeerChatMessageEntity>> =
    chatTick.map { withContext(Dispatchers.IO) { queryChatForHomey(homeyId) } }

  override suspend fun countMessagesForHomey(homeyId: String): Int =
    withContext(Dispatchers.IO) {
      helper.readableDatabase
        .rawQuery("SELECT COUNT(*) FROM peer_chat_messages WHERE homeyId = ?", arrayOf(homeyId))
        .use { cursor -> if (cursor.moveToFirst()) cursor.getInt(0) else 0 }
    }

  override suspend fun countBotMessagesForHomey(homeyId: String): Int =
    withContext(Dispatchers.IO) {
      helper.readableDatabase
        .rawQuery(
          "SELECT COUNT(*) FROM peer_chat_messages WHERE homeyId = ? AND isFromUser = 0",
          arrayOf(homeyId),
        )
        .use { cursor -> if (cursor.moveToFirst()) cursor.getInt(0) else 0 }
    }

  override suspend fun insertChatMessage(entity: PeerChatMessageEntity) {
    withContext(Dispatchers.IO) {
      val cv =
        ContentValues().apply {
          put("homeyId", entity.homeyId)
          put("isFromUser", if (entity.isFromUser) 1 else 0)
          put("text", entity.text)
          put("timestampMs", entity.timestampMs)
        }
      helper.writableDatabase.insertWithOnConflict(
        "peer_chat_messages",
        null,
        cv,
        SQLiteDatabase.CONFLICT_REPLACE,
      )
    }
    chatTick.value++
  }

  private fun queryUserResources(): List<UserResourceEntity> =
    buildList {
      helper.readableDatabase
        .rawQuery(
          "SELECT id, cityCode, name, categoryKey, address, hoursAndInfo, phone, createdAtMs FROM user_resources ORDER BY createdAtMs DESC",
          null,
        )
        .use { c ->
          while (c.moveToNext()) {
            add(
              UserResourceEntity(
                id = c.getString(0),
                cityCode = c.getString(1),
                name = c.getString(2),
                categoryKey = c.getString(3),
                address = c.getString(4),
                hoursAndInfo = c.getString(5),
                phone = c.getString(6),
                createdAtMs = c.getLong(7),
              )
            )
          }
        }
    }

  private fun queryVotes(): List<ResourceVoteEntity> =
    buildList {
      helper.readableDatabase
        .rawQuery("SELECT resourceId, voteValue FROM resource_votes", null)
        .use { c ->
          while (c.moveToNext()) {
            add(ResourceVoteEntity(resourceId = c.getString(0), voteValue = c.getInt(1)))
          }
        }
    }

  private fun queryUserHomeys(): List<UserHomeyEntity> =
    buildList {
      helper.readableDatabase
        .rawQuery(
          "SELECT id, cityCode, name, skillsCsv, quote, neighborhood, createdAtMs FROM user_homeys ORDER BY createdAtMs DESC",
          null,
        )
        .use { c ->
          while (c.moveToNext()) {
            add(
              UserHomeyEntity(
                id = c.getString(0),
                cityCode = c.getString(1),
                name = c.getString(2),
                skillsCsv = c.getString(3),
                quote = c.getString(4),
                neighborhood = c.getString(5),
                createdAtMs = c.getLong(6),
              )
            )
          }
        }
    }

  private fun queryUserEvents(): List<UserEventEntity> =
    buildList {
      helper.readableDatabase
        .rawQuery(
          "SELECT id, cityCode, title, whenAndWhere, details, createdAtMs FROM user_events ORDER BY createdAtMs DESC",
          null,
        )
        .use { c ->
          while (c.moveToNext()) {
            add(
              UserEventEntity(
                id = c.getString(0),
                cityCode = c.getString(1),
                title = c.getString(2),
                whenAndWhere = c.getString(3),
                details = c.getString(4),
                createdAtMs = c.getLong(5),
              )
            )
          }
        }
    }

  private fun queryEventRsvps(): List<EventRsvpEntity> =
    buildList {
      helper.readableDatabase
        .rawQuery("SELECT eventId, isGoing FROM event_rsvps", null)
        .use { c ->
          while (c.moveToNext()) {
            add(EventRsvpEntity(eventId = c.getString(0), isGoing = c.getInt(1) != 0))
          }
        }
    }

  private fun queryChatForHomey(homeyId: String): List<PeerChatMessageEntity> =
    buildList {
      helper.readableDatabase
        .rawQuery(
          "SELECT id, homeyId, isFromUser, text, timestampMs FROM peer_chat_messages WHERE homeyId = ? ORDER BY timestampMs ASC, id ASC",
          arrayOf(homeyId),
        )
        .use { c ->
          while (c.moveToNext()) {
            add(
              PeerChatMessageEntity(
                id = c.getLong(0),
                homeyId = c.getString(1),
                isFromUser = c.getInt(2) != 0,
                text = c.getString(3),
                timestampMs = c.getLong(4),
              )
            )
          }
        }
    }
}
