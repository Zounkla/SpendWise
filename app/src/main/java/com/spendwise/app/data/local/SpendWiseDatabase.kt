package com.spendwise.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.spendwise.app.data.local.entity.CategoryEntity
import com.spendwise.app.data.local.entity.ExpenseEntity
import java.util.UUID

@Database(
    entities = [ExpenseEntity::class, CategoryEntity::class],
    version = 1,
    exportSchema = false
)
abstract class SpendWiseDatabase : RoomDatabase() {

    abstract fun expenseDao(): ExpenseDao
    abstract fun categoryDao(): CategoryDao

    companion object {
        private const val NAME = "spendwise.db"

        @Volatile
        private var INSTANCE: SpendWiseDatabase? = null

        fun get(context: Context): SpendWiseDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: build(context).also { INSTANCE = it }
            }

        private fun build(context: Context): SpendWiseDatabase =
            Room.databaseBuilder(context.applicationContext, SpendWiseDatabase::class.java, NAME)
                .addCallback(object : Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)
                        seedCategories(db)
                    }
                })
                .build()

        /** Default categories inserted on first launch (cf. SPECIFICATIONS §4.2). */
        private fun seedCategories(db: SupportSQLiteDatabase) {
            val defaults = listOf(
                "Alimentation", "Transport", "Logement", "Loisirs",
                "Santé", "Shopping", "Factures", "Autre"
            )
            defaults.forEach { name ->
                val id = UUID.randomUUID().toString()
                db.execSQL(
                    "INSERT INTO categories (id, name, iconKey) VALUES (?, ?, NULL)",
                    arrayOf<Any>(id, name)
                )
            }
        }
    }
}