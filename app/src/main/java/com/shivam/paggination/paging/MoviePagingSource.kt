package com.shivam.paggination.paging

import android.util.Log
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.shivam.paggination.model.Search
import com.shivam.paggination.network.ApiServices
import java.lang.Exception
import javax.inject.Inject

class MoviePagingSource(val apiServices: ApiServices, val search: String) :
    PagingSource<Int, Search>() {

    //ex :-
    /*
    * 2 -> anchor position's previous + 1
    * 3 -> anchor position
    * 4 -> anchor position's next - 1
    * */
    override fun getRefreshKey(state: PagingState<Int, Search>): Int? {
        return state.anchorPosition?.let {
            state.closestPageToPosition(it)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(it)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Search> {
        return try {
            val position = params.key ?: 1
            val data = apiServices.getMovieSearch(
                search = search,
                page = position
            )
            LoadResult.Page(
                data = data.Search,
                prevKey = if (position == 1) null else position - 1,
                nextKey = if (position == data.Search.size) null else position + 1
            )
        } catch (e: Exception) {
            Log.d("error","${e.localizedMessage}")
            LoadResult.Error(e)
        }
    }
}