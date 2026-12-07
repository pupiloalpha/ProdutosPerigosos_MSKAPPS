package com.msk.produtosperigosos.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        Produto::class,
        Guia::class,
        Risco::class,
        Classe::class,
        Subclasse::class,
        Distancia::class,
        ReageAgua::class
    ],
    version = 11,
    exportSchema = false
)
abstract class ProdutoDB : RoomDatabase() {
    abstract fun produtoDAO(): ProdutoDAO

    companion object {
        @Volatile
        private var INSTANCE: ProdutoDB? = null

        private const val DATABASE_NAME = "produtos_perigosos_db"

        fun getDatabase(context: Context): ProdutoDB {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ProdutoDB::class.java,
                    DATABASE_NAME
                )
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance
                instance
            }
        }

        fun destruirEObterNovoBanco(context: Context): ProdutoDB {
            synchronized(this) {
                INSTANCE?.close()
                INSTANCE = null
                context.applicationContext.deleteDatabase(DATABASE_NAME)
                return getDatabase(context)
            }
        }
    }
}