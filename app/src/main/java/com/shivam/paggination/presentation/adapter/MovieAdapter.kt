package com.shivam.paggination.presentation.adapter

import android.util.Log
import android.view.ViewGroup
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager.widget.PagerAdapter
import com.bumptech.glide.Glide
import com.shivam.paggination.databinding.ItemMovieBinding
import com.shivam.paggination.model.Search

class MovieAdapter : PagingDataAdapter<Search, MovieAdapter.MovieViewHolder>(DIFF) {

    class MovieViewHolder(val binding: ItemMovieBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MovieViewHolder {
        return MovieViewHolder(
            ItemMovieBinding.inflate(
                android.view.LayoutInflater.from(parent.context),
                parent,
                false
            )
        )

    }

    override fun onBindViewHolder(
        holder: MovieViewHolder,
        position: Int
    ) {
        val item = getItem(position)
        Log.d("response" , item.toString())
        Glide.with(holder.binding.moviePoster)
            .load(item?.Poster)
            .into(holder.binding.moviePoster)
        holder.binding.movieTitle.text = item?.Title
        holder.binding.movieYear.text = item?.Year
    }


    companion object {
        val DIFF = object : DiffUtil.ItemCallback<Search>() {
            override fun areItemsTheSame(
                oldItem: Search,
                newItem: Search
            ): Boolean {
                return oldItem.imdbID == newItem.imdbID
            }

            override fun areContentsTheSame(
                oldItem: Search,
                newItem: Search
            ): Boolean {
                return oldItem == newItem
            }

        }
    }


}