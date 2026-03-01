package com.shivam.paggination.network

import com.shivam.paggination.model.MovieDetailResponse
import com.shivam.paggination.model.MovieSearchResponse
import com.shivam.paggination.util.Constant
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiServices {


    //https://www.omdbapi.com/?apikey=301b226&s=avenger&page=1
    @GET("/")
    suspend fun getMovieSearch(
        @Query("apikey") apikey: String = Constant.API_KEY,
        @Query("s") search: String,
        @Query("page") page: Int
    ): MovieSearchResponse


    //https://www.omdbapi.com/?i=tt3896198&apikey=301b226
    @GET("/")
    suspend fun getMovieDetail(
        @Query("i") i: String,
        @Query("apikey") apikey: String = Constant.API_KEY,
    ): MovieDetailResponse

}