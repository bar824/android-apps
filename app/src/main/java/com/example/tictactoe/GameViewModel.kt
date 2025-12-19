package com.example.tictactoe

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import java.util.UUID

class GameViewModel : ViewModel() {
    private val _gameModel = MutableLiveData<GameModel>()
    val gameModel: LiveData<GameModel> = _gameModel

    init {
        createGame()
    }

    fun createGame() {
        val newGame = GameModel(
            gameId = UUID.randomUUID().toString(),
            gameStatus = GameStatus.JOINED
        )
        _gameModel.postValue(newGame)
    }

    fun startGame() {
        _gameModel.value?.let {
            _gameModel.postValue(
                it.copy(
                    gameStatus = GameStatus.ONGOING,
                    filledPos = mutableListOf("", "", "", "", "", "", "", "", ""),
                    winner = ""
                )
            )
        }
    }

    fun onCellClicked(cellIndex: Int) {
        val currentGame = _gameModel.value
        if (currentGame == null || currentGame.gameStatus != GameStatus.ONGOING || currentGame.filledPos[cellIndex].isNotEmpty()) {
            return
        }

        val newFilledPos = currentGame.filledPos.toMutableList()
        newFilledPos[cellIndex] = currentGame.currentPlayer
        val newPlayer = if (currentGame.currentPlayer == "X") "O" else "X"

        val gameAfterMove = currentGame.copy(
            filledPos = newFilledPos,
            currentPlayer = newPlayer
        )

        val finalGame = checkForWinner(gameAfterMove)
        _gameModel.postValue(finalGame)
    }

    private fun checkForWinner(model: GameModel): GameModel {
        val winningPos = arrayOf(
            intArrayOf(0, 1, 2),
            intArrayOf(3, 4, 5),
            intArrayOf(6, 7, 8),
            intArrayOf(0, 3, 6),
            intArrayOf(1, 4, 7),
            intArrayOf(2, 5, 8),
            intArrayOf(0, 4, 8),
            intArrayOf(2, 4, 6),
        )

        for (i in winningPos) {
            if (
                model.filledPos[i[0]] == model.filledPos[i[1]] &&
                model.filledPos[i[1]] == model.filledPos[i[2]] &&
                model.filledPos[i[0]].isNotEmpty()
            ) {
                return model.copy(gameStatus = GameStatus.FINISHED, winner = model.filledPos[i[0]])
            }
        }

        if (model.filledPos.none { it.isEmpty() }) {
            return model.copy(gameStatus = GameStatus.FINISHED)
        }

        return model
    }
}
