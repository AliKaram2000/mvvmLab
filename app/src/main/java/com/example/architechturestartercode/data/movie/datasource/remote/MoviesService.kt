package com.example.architechturestartercode.data.movie.datasource.remote

import com.example.architechturestartercode.data.movie.model.MovieResponse
import kotlinx.coroutines.flow.Flow
import retrofit2.Response
import retrofit2.Call
import retrofit2.http.GET

interface MoviesService {
    @GET("discover/movie?api_key=dc876d95a4b11c207f31f96b13d81d72")
    suspend fun getMovies(): Response<MovieResponse>
}

