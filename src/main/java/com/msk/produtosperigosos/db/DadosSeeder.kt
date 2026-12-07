package com.msk.produtosperigosos.db

import android.content.Context
import android.util.Log
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.msk.produtosperigosos.R
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.lang.reflect.Type

object DadosSeeder {

    private const val TAG = "DadosSeeder"

    suspend fun popularBanco(contexto: Context, db: ProdutoDB): Boolean {
        return withContext(Dispatchers.IO) {
            try {
                val dao = db.produtoDAO()

                // Se o banco já contiver registros, aborta para não reexecutar
                if (dao.buscarTodos().isNotEmpty()) {
                    Log.d(TAG, "Banco de dados já alimentado previamente.")
                    return@withContext true
                }

                Log.d(TAG, "Iniciando leitura dos arquivos JSON e inserção no banco...")
                val gson = Gson()

                // 1. Guias
                val guias = carregarJsonList<Guia>(contexto, R.raw.guias, gson, object : TypeToken<List<Guia>>() {}.type)
                    ?.filterNotNull()
                if (!guias.isNullOrEmpty()) {
                    dao.inserirGuias(guias)
                }

                // 2. Riscos
                val riscos = carregarJsonList<Risco>(contexto, R.raw.riscos, gson, object : TypeToken<List<Risco>>() {}.type)
                    ?.filterNotNull()
                if (!riscos.isNullOrEmpty()) {
                    dao.inserirRiscos(riscos)
                }

                // 3. Classes
                val classes = carregarJsonList<Classe>(contexto, R.raw.classes_risco, gson, object : TypeToken<List<Classe>>() {}.type)
                    ?.filterNotNull()
                if (!classes.isNullOrEmpty()) {
                    dao.inserirClasses(classes)
                }

                // 4. Subclasses
                val subclasses = carregarJsonList<Subclasse>(contexto, R.raw.subclasses_risco, gson, object : TypeToken<List<Subclasse>>() {}.type)
                    ?.filterNotNull()
                if (!subclasses.isNullOrEmpty()) {
                    dao.inserirSubclasses(subclasses)
                }

                // 5. Produtos
                val produtos = carregarJsonList<Produto>(contexto, R.raw.produtos, gson, object : TypeToken<List<Produto>>() {}.type)
                    ?.filterNotNull()
                if (!produtos.isNullOrEmpty()) {
                    dao.inserirProdutos(produtos)
                }

                // 6. Distancias
                val distancias = carregarJsonList<Distancia>(contexto, R.raw.distancias, gson, object : TypeToken<List<Distancia>>() {}.type)
                    ?.filterNotNull()
                if (!distancias.isNullOrEmpty()) {
                    dao.inserirDistancias(distancias)
                }

                // 7. Reage Água
                val reageAgua = carregarJsonList<ReageAgua>(contexto, R.raw.reageagua, gson, object : TypeToken<List<ReageAgua>>() {}.type)
                    ?.filterNotNull()
                if (!reageAgua.isNullOrEmpty()) {
                    dao.inserirReageAgua(reageAgua)
                }

                Log.d(TAG, "Carga inicial do banco de dados concluída com sucesso!")
                true
            } catch (e: Exception) {
                Log.e(TAG, "Erro crítico ao popular o banco de dados", e)
                false
            }
        }
    }

    private fun <T> carregarJsonList(contexto: Context, resourceId: Int, gson: Gson, typeOfT: Type): List<T?>? {
        return try {
            contexto.resources.openRawResource(resourceId).use { inputStream ->
                val jsonString = inputStream.bufferedReader().use { it.readText() }
                gson.fromJson<List<T?>>(jsonString, typeOfT)
            }
        } catch (e: Exception) {
            Log.e(TAG, "Erro ao ler JSON com resource ID: $resourceId", e)
            null
        }
    }
}