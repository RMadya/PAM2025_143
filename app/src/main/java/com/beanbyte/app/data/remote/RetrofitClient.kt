package com.beanbyte.app.data.remote

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/**
 * Retrofit Client untuk koneksi ke MySQL backend via XAMPP
 * 
 * PENTING: Ganti BASE_URL sesuai dengan IP komputer Anda
 * - Untuk emulator: http://10.0.2.2/beanbyte/api/
 * - Untuk device fisik: http://192.168.x.x/beanbyte/api/ (ganti dengan IP komputer Anda)
 */
object RetrofitClient {
    
    // GANTI IP INI SESUAI DENGAN IP KOMPUTER ANDA
    private const val BASE_URL = "http://10.0.2.2/beanbyte/api/"
    
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }
    
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()
    
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    
    val apiService: ApiService = retrofit.create(ApiService::class.java)
}
