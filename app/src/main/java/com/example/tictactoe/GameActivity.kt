package com.example.tictactoe

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.tictactoe.databinding.ActivityGameBinding

class GameActivity : AppCompatActivity() {

    private lateinit var activityGameBinding: ActivityGameBinding
    private val viewModel: GameViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        activityGameBinding = ActivityGameBinding.inflate(layoutInflater)
        setContentView(activityGameBinding.root)

        activityGameBinding.btn0.setOnClickListener { viewModel.onCellClicked(0) }
        activityGameBinding.btn1.setOnClickListener { viewModel.onCellClicked(1) }
        activityGameBinding.btn2.setOnClickListener { viewModel.onCellClicked(2) }
        activityGameBinding.btn3.setOnClickListener { viewModel.onCellClicked(3) }
        activityGameBinding.btn4.setOnClickListener { viewModel.onCellClicked(4) }
        activityGameBinding.btn5.setOnClickListener { viewModel.onCellClicked(5) }
        activityGameBinding.btn6.setOnClickListener { viewModel.onCellClicked(6) }
        activityGameBinding.btn7.setOnClickListener { viewModel.onCellClicked(7) }
        activityGameBinding.btn8.setOnClickListener { viewModel.onCellClicked(8) }

        activityGameBinding.startGameBtn.setOnClickListener {
            viewModel.startGame()
        }

        viewModel.gameModel.observe(this) { gameModel ->
            setUI(gameModel)
        }
    }

    private fun setUI(gameModel: GameModel) {
        gameModel.apply {
            activityGameBinding.btn0.text = filledPos[0]
            activityGameBinding.btn1.text = filledPos[1]
            activityGameBinding.btn2.text = filledPos[2]
            activityGameBinding.btn3.text = filledPos[3]
            activityGameBinding.btn4.text = filledPos[4]
            activityGameBinding.btn5.text = filledPos[5]
            activityGameBinding.btn6.text = filledPos[6]
            activityGameBinding.btn7.text = filledPos[7]
            activityGameBinding.btn8.text = filledPos[8]

            activityGameBinding.startGameBtn.visibility = if (gameStatus == GameStatus.JOINED || gameStatus == GameStatus.FINISHED) View.VISIBLE else View.INVISIBLE

            activityGameBinding.gameStatusText.text = when (gameStatus) {
                GameStatus.CREATED -> "Game ID: $gameId"
                GameStatus.JOINED -> "Click on start game"
                GameStatus.ONGOING -> "${if (currentPlayer == "X") "Player 1 X's Turn" else "Player 2 O's Turn"}"
                GameStatus.FINISHED -> {
                    activityGameBinding.startGameBtn.text = "Play again"
                    if (winner.isNotEmpty()) {
                        if (winner == "X") "Player 1 Won" else "Player 2 Won"
                    } else {
                        "DRAW"
                    }
                }
            }
        }
    }
}
