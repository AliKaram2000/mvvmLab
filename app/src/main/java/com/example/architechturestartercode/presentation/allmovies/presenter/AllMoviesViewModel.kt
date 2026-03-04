package com.example.architechturestartercode.presentation.allmovies.presenter

import android.app.Application
import android.content.Context
import androidx.compose.runtime.MutableState
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.architechturestartercode.data.movie.MoviesRepository
import com.example.architechturestartercode.data.movie.model.Movie
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch

class AllMoviesViewModel(val app: Application): AndroidViewModel(app) {

    val repo = MoviesRepository(app)
    val isLoading = MutableStateFlow<Boolean>(false)
    val allMovies = MutableStateFlow<List<Movie>>(listOf<Movie>())
    val favMovies = MutableStateFlow<List<Movie>>(listOf<Movie>())
    val error = MutableStateFlow<String>("")
    val searchFlow = MutableSharedFlow<String>(replay = 0)
    val filteredMovies = MutableStateFlow<List<Movie>>(listOf<Movie>())


    init {
        getAllMovies()
        searchMovie()
    }

    fun getAllMovies() {
        viewModelScope.launch {
            isLoading.value = true
            repo.getAllMovies()
                .onSuccess {
                    isLoading.value = false
                    allMovies.value = it
                    filteredMovies.value = it
                }
                .onFailure {
                    isLoading.value = false
                    error.value = "Couldn't find any movies + ${it.message}"
                }
        }
    }

    fun addMovieToFavourites(movie: Movie) {
        viewModelScope.launch {
            repo.insertMovieToFav(movie)
        }
    }

    fun getFavouriteMovies() {
        viewModelScope.launch {
            repo.getAllFavMovies().collect {
                favMovies.value = it
            }
        }
    }

    fun removeMovieFromFavourites(movie: Movie) {
        viewModelScope.launch {
            repo.deleteMovieFromFav(movie)
        }
    }

    fun searchMovie() {
        viewModelScope.launch {
            searchFlow.collect { query ->
                /*filteredMovies.value = if (query.isBlank()) {
                    allMovies.value
                } else {
                    allMovies.value.filter { movie ->
                        movie.title.startsWith(query, ignoreCase = true)
                    }*/

                    /* val filtered = allMovies.value.filter { movie ->
                        movie.title.startsWith(query, ignoreCase = true)
                    }
                    allMovies.value = filtered*/

                    if (query.isBlank()) {
                    filteredMovies.value = allMovies.value
                } else {
                    filteredMovies.value = allMovies.value.filter { movie ->
                        movie.title.startsWith(query, ignoreCase = true)
                    }
                }
                }
            }
        }
    }

