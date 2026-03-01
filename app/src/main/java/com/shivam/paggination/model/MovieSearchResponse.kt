package com.shivam.paggination.model

import java.io.Serializable

data class MovieSearchResponse(
    val Response: String,
    val Search: List<Search>,
    val totalResults: String
): Serializable

data class Search(
    val Poster: String,
    val Title: String,
    val Type: String,
    val Year: String,
    val imdbID: String
) : Serializable