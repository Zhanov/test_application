package com.example.ozinsheapplication.data

import com.example.ozinsheapplication.data.model.byCategory.MainMoviesByCategoryResponse
import com.example.ozinsheapplication.data.model.login.LoginResponse
import com.example.ozinsheapplication.data.model.login.LoginRequest
import com.example.ozinsheapplication.data.model.homeFrag.MainMoviesResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface ApiService {
    @GET("/core/V1/movies_main")
    suspend fun getMainMovies(@Header("Authorization") token: String): MainMoviesResponse

    @POST("/auth/V1/signin")
    suspend fun loginUser(@Body loginRequest: LoginRequest): LoginResponse

    @GET("/core/V1/movies_main")
    suspend fun getMainMoviesByCategory(@Header("Authorization") token: String): MainMoviesByCategoryResponse
}