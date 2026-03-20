package com.example.videogameactivity.data

data class GameUiState(
    val playerName: String = "",
    val cards: List<MemoryCard> = emptyList(),
    val firstSelectedIndex: Int? = null,
    val secondSelectedIndex: Int? = null,
    val attempts: Int = 0,
    val matchesFound: Int = 0,
    val isChecking: Boolean = false,
    val isGameFinished: Boolean = false
)