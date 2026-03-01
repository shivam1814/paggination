package com.shivam.paggination.repository

import androidx.lifecycle.LiveData
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.liveData
import com.shivam.paggination.model.Search
import com.shivam.paggination.network.ApiServices
import com.shivam.paggination.paging.MoviePagingSource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MovieRepository @Inject constructor(val apiServices: ApiServices) {

    fun getMovieSearchData(query: String): Flow<PagingData<Search>> {
        return Pager(
            config = PagingConfig(pageSize = 10, enablePlaceholders = false),
            pagingSourceFactory = {
                MoviePagingSource(apiServices, query)
            }
        ).flow
    }

}