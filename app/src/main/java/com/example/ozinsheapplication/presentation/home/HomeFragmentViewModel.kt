package com.example.ozinsheapplication.presentation.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ozinsheapplication.data.ApiService
import com.example.ozinsheapplication.data.ServiceBuilder
import com.example.ozinsheapplication.data.model.byCategory.MainMoviesByCategoryResponse
import com.example.ozinsheapplication.data.model.homeFrag.MainMoviesResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class HomeFragmentViewModel:ViewModel() {
    private val _mainMoviesResponse: MutableLiveData<MainMoviesResponse> = MutableLiveData()
    val mainMoviesResponse: LiveData<MainMoviesResponse> = _mainMoviesResponse

    private val _moviesByCategoryMainModel: MutableLiveData<MainMoviesByCategoryResponse> = MutableLiveData()
    val moviesByCategoryMainModel: LiveData<MainMoviesByCategoryResponse> = _moviesByCategoryMainModel

    private val _errorResponce: MutableLiveData<String> = MutableLiveData()
    val errorResponce: LiveData<String> = _errorResponce


    fun getMainMovies(token: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val response = ServiceBuilder.buildService(ApiService::class.java)

            runCatching { response.getMainMovies("Bearer $token") }
                .onSuccess {
                    _mainMoviesResponse.postValue(it)
                }
                .onFailure {
                    _errorResponce.postValue(it.message)

                }
        }
    }
    fun getMainMoviesByCategory(token: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val response = ServiceBuilder.buildService(ApiService::class.java)

            runCatching { response.getMainMoviesByCategory("Bearer $token") }
                .onSuccess {
                    _moviesByCategoryMainModel.postValue(it)
                }
                .onFailure {
                    _errorResponce.postValue(it.message)
                }
        }
    }
}