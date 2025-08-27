package com.example.ozinsheapplication.data.model.byCategory


import com.google.gson.annotations.SerializedName

data class MainMoviesByCategoryResponseItem(
    @SerializedName("categoryId")
    val categoryId: Int, // 8
    @SerializedName("categoryName")
    val categoryName: String, // Толықметрлі мультфильмдер
    @SerializedName("movies")
    val movies: List<Movy>
)