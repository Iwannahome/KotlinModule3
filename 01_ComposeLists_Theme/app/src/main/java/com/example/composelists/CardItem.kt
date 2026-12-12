package com.example.composelists

import androidx.annotation.DrawableRes

/** Элемент списка: заголовок, описание и идентификатор ресурса изображения. */
data class CardItem(
    val id: Int,
    val title: String,
    val description: String,
    @DrawableRes val imageRes: Int
)

val cardList = listOf(
    CardItem(1, "Горы", "Пейзаж и чистый воздух", R.drawable.img_mountains),
    CardItem(2, "Музыка", "Любимые композиции и плейлисты", R.drawable.img_music),
    CardItem(3, "Книги", "Чтение и саморазвитие", R.drawable.img_books),
    CardItem(4, "Путешествия", "Новые места и впечатления", R.drawable.img_travel),
    CardItem(5, "Кофе", "Утренний ритуал и тихие вечера", R.drawable.img_coffee),
    CardItem(6, "Фотография", "Кадры, которые хочется сохранить", R.drawable.img_camera),
    CardItem(7, "Космос", "Звёзды, планеты и полёты", R.drawable.img_space),
    CardItem(8, "Лес", "Прогулки и тишина", R.drawable.img_forest)
)
