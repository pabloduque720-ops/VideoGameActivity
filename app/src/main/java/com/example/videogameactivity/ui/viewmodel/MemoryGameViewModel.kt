package com.example.videogameactivity.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.videogameactivity.data.GameUiState
import com.example.videogameactivity.data.MemoryCard
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MemoryGameViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    init {
        resetGame()
    }

    fun setPlayerName(name: String) {
        _uiState.value = _uiState.value.copy(playerName = name)
    }

    fun resetGame() {
        val values = listOf("A", "B", "C", "D", "E", "F", "G", "H")
        val deck = (values + values)
            .shuffled()
            .mapIndexed { index, value ->
                MemoryCard(id = index, value = value)
            }

        _uiState.value = GameUiState(
            playerName = _uiState.value.playerName,
            cards = deck
        )
    }

    fun onCardClicked(index: Int) {
        val state = _uiState.value
        val cards = state.cards

        if (state.isChecking) return
        if (cards[index].isFaceUp || cards[index].isMatched) return

        val updatedCards = cards.toMutableList()
        updatedCards[index] = updatedCards[index].copy(isFaceUp = true)

        if (state.firstSelectedIndex == null) {
            _uiState.value = state.copy(
                cards = updatedCards,
                firstSelectedIndex = index
            )
            return
        }

        if (state.secondSelectedIndex == null && index != state.firstSelectedIndex) {
            _uiState.value = state.copy(
                cards = updatedCards,
                secondSelectedIndex = index,
                attempts = state.attempts + 1,
                isChecking = true
            )

            checkMatch()
        }
    }

    private fun checkMatch() {
        viewModelScope.launch {
            val state = _uiState.value
            val firstIndex = state.firstSelectedIndex ?: return@launch
            val secondIndex = state.secondSelectedIndex ?: return@launch

            val cards = state.cards.toMutableList()
            val firstCard = cards[firstIndex]
            val secondCard = cards[secondIndex]

            if (firstCard.value == secondCard.value) {
                cards[firstIndex] = firstCard.copy(isMatched = true)
                cards[secondIndex] = secondCard.copy(isMatched = true)

                val matches = state.matchesFound + 1
                val finished = matches == 8

                _uiState.value = state.copy(
                    cards = cards,
                    firstSelectedIndex = null,
                    secondSelectedIndex = null,
                    matchesFound = matches,
                    isChecking = false,
                    isGameFinished = finished
                )
            } else {
                delay(1000)

                cards[firstIndex] = cards[firstIndex].copy(isFaceUp = false)
                cards[secondIndex] = cards[secondIndex].copy(isFaceUp = false)

                _uiState.value = state.copy(
                    cards = cards,
                    firstSelectedIndex = null,
                    secondSelectedIndex = null,
                    isChecking = false
                )
            }
        }
    }
}