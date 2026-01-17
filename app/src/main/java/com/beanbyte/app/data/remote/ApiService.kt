package com.beanbyte.app.data.remote

import com.beanbyte.app.data.model.Menu
import com.beanbyte.app.data.model.Pengguna
import com.beanbyte.app.data.model.Pesanan
import com.beanbyte.app.data.model.LoginRequest
import com.beanbyte.app.data.model.LoginResponse
import retrofit2.Response
import retrofit2.http.*

/**
 * API Service untuk komunikasi dengan MySQL backend melalui XAMPP
 * Base URL: http://localhost/beanbyte/api/
 */
interface ApiService {
    
    // Authentication Endpoints
    @POST("auth/login.php")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>
    
    @POST("auth/register.php")
    suspend fun register(@Body pengguna: Pengguna): Response<ApiResponse>
    
    // Menu Endpoints
    @GET("menu/get_all.php")
    suspend fun getAllMenu(): Response<List<Menu>>
    
    @GET("menu/get_by_id.php")
    suspend fun getMenuById(@Query("id") id: String): Response<Menu>
    
    @GET("menu/get_by_category.php")
    suspend fun getMenuByCategory(@Query("kategori") kategori: String): Response<List<Menu>>
    
    @GET("menu/search.php")
    suspend fun searchMenu(@Query("query") query: String): Response<List<Menu>>
    
    @POST("menu/create.php")
    suspend fun createMenu(@Body menu: Menu): Response<ApiResponse>
    
    @PUT("menu/update.php")
    suspend fun updateMenu(@Body menu: Menu): Response<ApiResponse>
    
    @DELETE("menu/delete.php")
    suspend fun deleteMenu(@Query("id") id: String): Response<ApiResponse>
    
    // Order Endpoints
    @GET("pesanan/get_all.php")
    suspend fun getAllPesanan(): Response<List<Pesanan>>
    
    @GET("pesanan/get_by_user.php")
    suspend fun getPesananByUser(@Query("id_user") idUser: String): Response<List<Pesanan>>
    
    @POST("pesanan/create.php")
    suspend fun createPesanan(@Body pesanan: Pesanan): Response<ApiResponse>
    
    @PUT("pesanan/update_status.php")
    suspend fun updatePesananStatus(
        @Query("id") idPesanan: String,
        @Query("status") status: String
    ): Response<ApiResponse>
}

/**
 * Generic API Response
 */
data class ApiResponse(
    val success: Boolean,
    val message: String,
    val data: Any? = null
)
