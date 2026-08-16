package com.example.data.remote

import com.squareup.moshi.Json
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query
import java.util.concurrent.TimeUnit

data class LiturgiaApiResponse(
    @Json(name = "data") val data: String? = null,
    @Json(name = "liturgia") val liturgia: String? = null,
    @Json(name = "cor") val cor: String? = null,
    @Json(name = "dia") val dia: String? = null,
    @Json(name = "oferendas") val oferendas: String? = null,
    @Json(name = "comunhao") val comunhao: String? = null,
    @Json(name = "primeiraLeitura") val primeiraLeitura: LeituraDto? = null,
    @Json(name = "segundaLeitura") val segundaLeitura: Any? = null, // pode ser LeituraDto ou String vazia/null
    @Json(name = "salmo") val salmo: SalmoDto? = null,
    @Json(name = "evangelho") val evangelho: LeituraDto? = null
)

data class LeituraDto(
    @Json(name = "referencia") val referencia: String? = null,
    @Json(name = "titulo") val titulo: String? = null,
    @Json(name = "texto") val texto: String? = null
)

data class SalmoDto(
    @Json(name = "referencia") val referencia: String? = null,
    @Json(name = "refrao") val refrao: String? = null,
    @Json(name = "texto") val texto: String? = null
)

interface LiturgiaApi {
    @GET("/")
    suspend fun getLiturgiaDoDia(
        @Query("dia") dia: Int? = null,
        @Query("mes") mes: Int? = null,
        @Query("ano") ano: Int? = null
    ): LiturgiaApiResponse
}

object LiturgyApiClient {
    private const val BASE_URL = "https://liturgia.up.railway.app/"

    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(5, TimeUnit.SECONDS)
        .readTimeout(5, TimeUnit.SECONDS)
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BASIC
        })
        .build()

    val api: LiturgiaApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(LiturgiaApi::class.java)
    }
}
