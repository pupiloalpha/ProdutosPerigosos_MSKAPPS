package com.msk.produtosperigosos.db

import androidx.annotation.Keep
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Keep
@Entity(tableName = "guias")
data class Guia(
    @PrimaryKey
    @SerializedName("numeroGuia") val numeroGuia: Int = 0,
    @SerializedName("nome") val nome: String = "",
    @SerializedName("riscoIncendio") val riscoIncendio: String = "",
    @SerializedName("riscoSaude") val riscoSaude: String = "",
    @SerializedName("isolamento") val isolamento: String = "",
    @SerializedName("epi") val epi: String = "",
    @SerializedName("evacuacao") val evacuacao: String = ""
)

@Keep
@Entity(tableName = "riscos")
data class Risco(
    @PrimaryKey
    @SerializedName("codigo") val codigo: String = "",
    @SerializedName("titulo") val titulo: String = "",
    @SerializedName("descricao") val descricao: String = "",
    @SerializedName("reacao_agua") val reacao_agua: Boolean = false
)

@Keep
@Entity(tableName = "classes")
data class Classe(
    @PrimaryKey
    @SerializedName("id") val id: Int = 0,
    @SerializedName("codigo") val codigo: String = "",
    @SerializedName("titulo_curto") val titulo_curto: String = "",
    @SerializedName("titulo_exibicao") val titulo_exibicao: String = "",
    @SerializedName("descricao") val descricao: String = ""
)

@Keep
@Entity(tableName = "subclasses")
data class Subclasse(
    @PrimaryKey
    @SerializedName("codigo") val codigo: String = "",
    @SerializedName("classe_id") val classe_id: Int = 0,
    @SerializedName("titulo") val titulo: String = "",
    @SerializedName("nome") val nome: String = "",
    @SerializedName("descricao") val descricao: String = ""
)

@Keep
@Entity(tableName = "produtos")
data class Produto(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @SerializedName("numeroONU") val numeroONU: String = "",
    @SerializedName("descricao") val descricao: String = "",
    @SerializedName("guiaRisco") val guiaRisco: Int = 0,
    @SerializedName("classeRisco") val classeRisco: String = "",
    @SerializedName("numeroRisco") val numeroRisco: String = ""
)

@Keep
@Entity(tableName = "distancias")
data class Distancia(
    @PrimaryKey
    @SerializedName("onu") val onu: String = "",
    @SerializedName("derramePequenoIsolar") val derramePequenoIsolar: String? = "",
    @SerializedName("derramePequenoProtegerDia") val derramePequenoProtegerDia: String? = "",
    @SerializedName("derramePequenoProtegerNoite") val derramePequenoProtegerNoite: String? = "",
    @SerializedName("derrameGrandeIsolar") val derrameGrandeIsolar: String? = "",
    @SerializedName("derrameGrandeProtegerDia") val derrameGrandeProtegerDia: String? = "",
    @SerializedName("derrameGrandeProtegerNoite") val derrameGrandeProtegerNoite: String? = ""
)

@Keep
@Entity(tableName = "reage_agua")
data class ReageAgua(
    @PrimaryKey
    @SerializedName("onu") val onu: String = "",
    @SerializedName("gasToxicoCodigo") val gasToxicoCodigo: String? = "",
    @SerializedName("gasToxicoDescricao") val gasToxicoDescricao: String? = ""
)