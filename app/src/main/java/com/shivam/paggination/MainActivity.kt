package com.shivam.paggination

import android.os.Bundle
import android.util.Log
import android.widget.SearchView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.core.widget.doAfterTextChanged
import androidx.lifecycle.lifecycleScope
import androidx.paging.LoadState
import androidx.recyclerview.widget.LinearLayoutManager
import com.shivam.paggination.databinding.ActivityMainBinding
import com.shivam.paggination.presentation.adapter.MovieAdapter
import com.shivam.paggination.presentation.state.UiState
import com.shivam.paggination.presentation.viewModel.MoviesViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {


    private val adapter = MovieAdapter()
    private val viewModel: MoviesViewModel by viewModels()

    private val binding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        binding.movieSearch.doAfterTextChanged {
            viewModel.updateQuery(it.toString())
        }

        binding.movieRv.layoutManager = LinearLayoutManager(this)
        binding.movieRv.adapter = adapter

        viewModel.fetchMoviesSearchData()

        viewModel.uiState.observe(this) { state ->

            when (state) {
                is UiState.Loading -> {
                    binding.progressBar.isVisible = true
                }

                is UiState.Error -> {
                    binding.progressBar.isVisible = false
                }

                is UiState.Success -> {
//                    binding.progressBar.isVisible = false
                    adapter.submitData(lifecycle, state.searchData)
                }

            }

        }

        observeLoadingState()


    }


    private fun observeLoadingState() {
        lifecycleScope.launch {
            adapter.loadStateFlow.collect { loadStates ->
                // 1. Check if we are currently loading
                val isRefreshing = loadStates.refresh is LoadState.Loading

                // 2. Check if we have finished loading and the list is empty
                val isListEmpty = loadStates.refresh is LoadState.NotLoading && adapter.itemCount == 0

                // 3. Update UI visibility
                binding.progressBar.isVisible = isRefreshing

                // Show RV only if not refreshing and we have items
                binding.movieRv.isVisible = !isRefreshing && adapter.itemCount > 0

                // Show "No Data" only if we aren't loading and the list is actually empty
                binding.txtStatus.isVisible = !isRefreshing && isListEmpty
            }
        }
    }
}