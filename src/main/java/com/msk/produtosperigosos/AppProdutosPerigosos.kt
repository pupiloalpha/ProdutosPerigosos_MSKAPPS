package com.msk.produtosperigosos

import android.app.Application
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.util.Log
import com.msk.produtosperigosos.db.DadosSeeder
import com.msk.produtosperigosos.db.ProdutoDAO
import com.msk.produtosperigosos.db.ProdutoDB
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class AppProdutosPerigosos : Application() {

    val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    @Volatile
    private var dbInstance: ProdutoDB? = null

    val database: ProdutoDB
        get() {
            return dbInstance ?: synchronized(this) {
                dbInstance ?: ProdutoDB.getDatabase(this).also { dbInstance = it }
            }
        }

    val produtoPerigosoDao: ProdutoDAO
        get() = database.produtoDAO()

    override fun onCreate() {
        super.onCreate()

        applicationScope.launch {
            try {
                verificarEAtualizarBancoSincrono()
                val populado = DadosSeeder.popularBanco(this@AppProdutosPerigosos, database)
                if (!populado) {
                    Log.e("AppProdutosPerigosos", "Falha ao popular o banco de dados via Seeder.")
                }
            } catch (e: Exception) {
                Log.e("AppProdutosPerigosos", "Erro crítico ao inicializar e popular o banco de dados", e)
            }
        }
    }

    private fun verificarEAtualizarBancoSincrono() {
        val prefs = getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
        val versionCodeAtual = getAppVersionCode()
        val versionCodeSalvo = prefs.getInt("last_version_code", -1)

        if (versionCodeAtual != versionCodeSalvo) {
            Log.i("AppProdutosPerigosos", "Nova versão ou instalação detectada ($versionCodeAtual). Resetando banco de dados...")
            dbInstance = ProdutoDB.destruirEObterNovoBanco(this)
            prefs.edit().putInt("last_version_code", versionCodeAtual).apply()
        } else {
            if (dbInstance == null) {
                dbInstance = ProdutoDB.getDatabase(this)
            }
        }
    }

    private fun getAppVersionCode(): Int {
        return try {
            val pInfo = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                packageManager.getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(0))
            } else {
                @Suppress("DEPRECATION")
                packageManager.getPackageInfo(packageName, 0)
            }

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                pInfo.longVersionCode.toInt()
            } else {
                @Suppress("DEPRECATION")
                pInfo.versionCode
            }
        } catch (e: Exception) {
            Log.e("AppProdutosPerigosos", "Erro ao obter versionCode", e)
            1
        }
    }
}