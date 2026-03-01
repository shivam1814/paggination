package com.shivam.paggination.presentation.viewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.shivam.paggination.presentation.state.UiState
import com.shivam.paggination.repository.MovieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MoviesViewModel @Inject constructor(val repository: MovieRepository) : ViewModel() {


    private val _uiState = MutableLiveData<UiState>()
    val uiState = _uiState

    private var mQuery: String = ""

    fun fetchMoviesSearchData() {
        viewModelScope.launch {
            _uiState.postValue(UiState.Loading)

            runCatching {
                repository.getMovieSearchData(mQuery).collect {
                    _uiState.postValue(UiState.Success(it))
                }
            }.onFailure {
                _uiState.postValue(UiState.Error(it.message))
            }


        }
    }

    fun updateQuery(query: String) {
        if(query == "") return
        mQuery = query
        fetchMoviesSearchData()
    }


}