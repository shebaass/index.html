package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
  entities =
    [
      UserResourceEntity::class,
      ResourceVoteEntity::class,
      UserHomeyEntity::class,
      UserEventEntity::class,
      EventRsvpEntity::class,
      PeerChatMessageEntity::class,
    ],
  version = 1,
  exportSchema = false,
)
abstract class AppDatabase : RoomDatabase() {
  abstract fun homeyDao(): HomeyDao

  companion object {
    @Volatile private var INSTANCE: AppDatabase? = null

    fun getInstance(context: Context): AppDatabase =
      INSTANCE
        ?: synchronized(this) {
          INSTANCE
            ?: Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "homey_offline.db",
              )
              .build()
              .also { INSTANCE = it }
        }
  }
}
