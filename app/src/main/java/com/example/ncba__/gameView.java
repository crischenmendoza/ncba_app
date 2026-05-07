package com.example.ncba__;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.Random;

public class gameView extends AppCompatActivity {

    Button btnReset;
    ImageButton btnRockImg, btnPaperImg, btnScissorsImg;
    TextView txtHumanChoice, txtComputerChoice, txtWinner, txtWinCount, txtTieCount, txtLooseCount;
    ImageView winnerImg, humanChoiceImg, computerChoiceImg;

    int winCount, tieCount, looseCount;

    enum Choice {ROCK, PAPER, SCISSORS}
    enum Winner {HUMAN, COMPUTER, TIE}

    Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gameview);

        winCount = 0;
        looseCount = 0;
        tieCount = 0;

        // Hooking up the buttons
        btnReset = findViewById(R.id.btnReset);
        btnRockImg = findViewById(R.id.btnRockImg);
        btnPaperImg = findViewById(R.id.btnPaperImg);
        btnScissorsImg = findViewById(R.id.btnScissorsImg);

        txtComputerChoice = findViewById(R.id.txtComputerChoice);
        txtHumanChoice = findViewById(R.id.txtHumanChoice);
        txtWinner = findViewById(R.id.txtWinner);
        txtWinCount = findViewById(R.id.txtWinCount);
        txtTieCount = findViewById(R.id.txtTieCount);
        txtLooseCount = findViewById(R.id.txtLooseCount);

        winnerImg = findViewById(R.id.winnerImg);
        humanChoiceImg = findViewById(R.id.humanChoiceImg);
        computerChoiceImg = findViewById(R.id.computerChoiceImg);

        // Button functions
        btnRockImg.setOnClickListener(v -> {
            Log.d("myMsg", "btnRockImg Pressed...");
            playGame(Choice.ROCK);
        });

        btnPaperImg.setOnClickListener(v -> {
            Log.d("myMsg", "btnPaperImg Pressed");
            playGame(Choice.PAPER);
        });

        btnScissorsImg.setOnClickListener(v -> {
            Log.d("myMsg", "btnScissorsImg Clicked");
            playGame(Choice.SCISSORS);
        });

        btnReset.setOnClickListener(v -> resetGame());
    }

    void playGame(Choice humanChoice) {
        Choice computerChoice = Choice.values()[random.nextInt(3)];
        String stringHumanChoice = "", stringComputerChoice = "", stringWinner = "";
        Winner gameResult = Winner.TIE;

        humanChoiceImg.setVisibility(View.VISIBLE);
        txtHumanChoice.setText("You chose " + humanChoice);
        switch (humanChoice) {
            case ROCK:
                humanChoiceImg.setImageResource(R.drawable.rocklogo);
                stringHumanChoice = "Rock";
                break;
            case PAPER:
                humanChoiceImg.setImageResource(R.drawable.paperlogo);
                stringHumanChoice = "Paper";
                break;
            case SCISSORS:
                humanChoiceImg.setImageResource(R.drawable.scissorslogo);
                stringHumanChoice = "Scissors";
                break;
        }

        computerChoiceImg.setVisibility(View.VISIBLE);
        switch (computerChoice) {
            case ROCK:
                computerChoiceImg.setImageResource(R.drawable.rocklogo);
                stringComputerChoice = "Rock";
                break;
            case PAPER:
                computerChoiceImg.setImageResource(R.drawable.paperlogo);
                stringComputerChoice = "Paper";
                break;
            case SCISSORS:
                computerChoiceImg.setImageResource(R.drawable.scissorslogo);
                stringComputerChoice = "Scissors";
                break;
        }

        txtComputerChoice.setText("Computer chose " + stringComputerChoice);

        if (humanChoice == computerChoice) {
            gameResult = Winner.TIE;
            tieCount++;
        } else if ((humanChoice == Choice.ROCK && computerChoice == Choice.SCISSORS) ||
                (humanChoice == Choice.PAPER && computerChoice == Choice.ROCK) ||
                (humanChoice == Choice.SCISSORS && computerChoice == Choice.PAPER)) {
            gameResult = Winner.HUMAN;
            winCount++;
        } else {
            gameResult = Winner.COMPUTER;
            looseCount++;
        }

        // Update counts
        txtWinCount.setText(String.valueOf(winCount));
        txtTieCount.setText(String.valueOf(tieCount));
        txtLooseCount.setText(String.valueOf(looseCount));

        // Check for a winner
        if (winCount == 5) {
            showWinnerDialog("You win this round! 🎉");
            resetGame();
        } else if (looseCount == 5) {
            showWinnerDialog("The computer wins this round. 😞");
            resetGame();
        }

        // Check if the scores are tied at five points
        if (winCount == 5 && looseCount == 5) {
            showWinnerDialog("It's a tie! Both players reached five points! 💖");
            resetGame();
        }

        // Determine and display the winner text
        switch (gameResult) {
            case TIE:
                stringWinner = "It's a tie!";
                txtWinner.setTextColor(Color.parseColor("#808080"));
                winnerImg.setImageResource(R.drawable.tieimg);
                break;
            case HUMAN:
                stringWinner = "Human wins.";
                txtWinner.setTextColor(Color.parseColor("#00FF00"));
                winnerImg.setImageResource(R.drawable.winimg);
                break;
            case COMPUTER:
                stringWinner = "The Artificial Intelligence Rules again!";
                txtWinner.setTextColor(Color.parseColor("#FF0000"));
                winnerImg.setImageResource(R.drawable.looseimg);
                break;
        }

        txtWinner.setText(stringWinner);
    }

    private void showWinnerDialog(String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        // Inflate the custom layout
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_custom, null);

        // Find TextView and Button in the custom layout
        TextView dialogMessage = dialogView.findViewById(R.id.dialogMessage);
        Button dialogButton = dialogView.findViewById(R.id.dialogButton);

        // Set the message
        dialogMessage.setText(message);

        // Create the dialog
        AlertDialog dialog = builder.setView(dialogView).create();

        // Set the button's OnClickListener
        dialogButton.setOnClickListener(v -> dialog.dismiss()); // dismiss the dialog when button clicked

        // Show the dialog
        dialog.show();
    }

    private void resetGame() {
        winCount = 0;
        tieCount = 0;
        looseCount = 0;

        // Reset the UI elements as necessary
        txtWinCount.setText("0");
        txtTieCount.setText("0");
        txtLooseCount.setText("0");
        txtHumanChoice.setText("");
        txtComputerChoice.setText("");
        txtWinner.setText("");
        humanChoiceImg.setVisibility(View.INVISIBLE);
        computerChoiceImg.setVisibility(View.INVISIBLE);
        winnerImg.setImageResource(R.drawable.thinkingimg);
    }
}