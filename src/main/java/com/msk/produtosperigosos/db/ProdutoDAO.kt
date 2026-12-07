package com.msk.produtosperigosos.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface ProdutoDAO {

    @Query("SELECT * FROM riscos ORDER BY codigo ASC")
    suspend fun buscarTodosRiscos(): List<Risco>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserirGuias(guias: List<Guia>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserirRiscos(riscos: List<Risco>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserirClasses(classes: List<Classe>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserirSubclasses(subclasses: List<Subclasse>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserirProdutos(produtos: List<Produto>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserirDistancias(distancias: List<Distancia>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserirReageAgua(reageAgua: List<ReageAgua>)

    @Query("SELECT * FROM produtos ORDER BY numeroONU ASC")
    suspend fun buscarTodos(): List<Produto>

    @Query("SELECT * FROM produtos WHERE numeroONU LIKE :query OR descricao LIKE :query ORDER BY numeroONU ASC")
    suspend fun pesquisarProdutos(query: String): List<Produto>

    @Query("SELECT * FROM classes WHERE id = :classeId")
    suspend fun buscarClassePorId(classeId: Int): Classe?

    @Query("SELECT * FROM subclasses WHERE classe_id = :classeId")
    suspend fun buscarSubclassesPorClasseId(classeId: Int): List<Subclasse>

    @Query("SELECT * FROM produtos WHERE numeroONU = :onu")
    suspend fun buscarProdutoPorOnu(onu: String): List<Produto>

    @Query("SELECT * FROM guias WHERE numeroGuia = :id")
    suspend fun buscarGuiaPorId(id: Int): Guia?

    @Query("SELECT * FROM distancias WHERE onu = :onu")
    suspend fun buscarDistanciaPorOnu(onu: String): Distancia?

    @Query("SELECT * FROM reage_agua WHERE onu = :onu")
    suspend fun buscarReageAguaPorOnu(onu: String): ReageAgua?

    @Query("SELECT * FROM riscos WHERE codigo = :codigo")
    suspend fun buscarRiscoPorCodigo(codigo: String): Risco?

    @Query("SELECT * FROM classes WHERE codigo = :codigo")
    suspend fun buscarClassePorCodigo(codigo: String): Classe?

    @Query("SELECT * FROM subclasses WHERE codigo = :codigo")
    suspend fun buscarSubclassePorCodigo(codigo: String): Subclasse?

    @Query("SELECT * FROM produtos WHERE id = :id")
    suspend fun buscarProdutoPorId(id: Int): Produto?
}
