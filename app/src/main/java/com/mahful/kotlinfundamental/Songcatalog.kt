package com.mahful.kotlinfundamental

class Song(
    val title: String,
    val artist: String,
    val yearPublished: Int,
    val playCount: Int
) {
    val isPopular: Boolean
        get() = playCount >= 1000

    fun printDescription() {
        println("\"$title\", performed by $artist, was released in $yearPublished.")
    }
}

fun main() {
    val song1 = Song("Musik", "Colorcode", 2023, 2000)
    val song2 = Song("Lagu Santai", "Indie Band", 2020, 500)

    song1.printDescription()
    println("Popular: ${song1.isPopular}")

    song2.printDescription()
    println("Popular: ${song2.isPopular}")
}