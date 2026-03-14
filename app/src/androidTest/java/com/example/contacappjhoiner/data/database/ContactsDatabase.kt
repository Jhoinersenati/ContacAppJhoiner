package com.example.contacappjhoiner.data.database

import android.content.Context // 1. Corregido 'content' y 'Context'
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.contacappjhoiner.data.dao.ContactDao
import com.example.contacappjhoiner.data.model.Contact

@Database(
    entities = [Contact::class], // 2. Corregido 'Contact' (singular) y 'class'
    version = 1,
    exportSchema = false
)
abstract class ContactDatabase : RoomDatabase() { // 3. Corregido 'RoomDatabase' y quitado paréntesis extra

    abstract fun contactDao(): ContactDao

    companion object {
        @Volatile
        private var INSTANCE: ContactDatabase? = null

        fun getDatabase(context: Context): ContactDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ContactDatabase::class.java,
                    "contact_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}