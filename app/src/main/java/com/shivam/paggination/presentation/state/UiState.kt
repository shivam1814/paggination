package com.shivam.paggination.presentation.state

import androidx.paging.PagingData
import com.shivam.paggination.model.Search

sealed interface UiState {

    object Loading : UiState

    class Error(val msg: String?) : UiState

    class Success(val searchData: PagingData<Search>) : UiState

}