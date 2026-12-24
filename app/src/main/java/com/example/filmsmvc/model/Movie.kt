package com.example.filmsmvc.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@Entity(tableName = "movies")
@JsonClass(generateAdapter = true)
data class Movie(
    @PrimaryKey
    @Json(name = "imdbID")
    val imdbID: String,

    @Json(name = "Title")
    val title: String,

    @Json(name = "Year")
    val year: String?,

    @Json(name = "Poster")
    val poster: String?,

    //эти поля придут только при запросе деталей, но они есть в классе.
    @Json(name = "Plot")
    val plot: String? = "",

    @Json(name = "imdbRating")
    val rating: String? = "",

    //локалное поле для Room и UI, в json его нет.
    var isFavorite: Boolean = false
)