package com.example.tic;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class RPSActivity extends AppCompatActivity {

    TextView result;
    TextView score;

    int playerScore = 0;
    int computerScore = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_rpsactivity);

        result =
                findViewById(R.id.result);

        score =
                findViewById(R.id.score);

        updateScore();

    }

    public void choose(View view){

        String player =
                view.getTag().toString();

        String[] moves = {

                "Rock",

                "Paper",

                "Scissors"

        };

        String computer =
                moves[
                        (int)
                                (Math.random()*3)
                        ];

        String winner;

        if(
                player.equals(computer)
        ){

            winner =
                    "🤝 Draw";

        }

        else if(

                player.equals("Rock")
                        &&
                        computer.equals("Scissors")

                        ||

                        player.equals("Paper")
                                &&
                                computer.equals("Rock")

                        ||

                        player.equals("Scissors")
                                &&
                                computer.equals("Paper")

        ){

            playerScore++;

            winner =
                    "🎉 You Win";

        }

        else{

            computerScore++;

            winner =
                    "🤖 Computer Wins";

        }

        result.setText(

                "YOU : "

                        +

                        player

                        +

                        "\n\n"

                        +

                        "COMPUTER : "

                        +

                        computer

                        +

                        "\n\n"

                        +

                        winner

        );

        updateScore();

    }

    private void updateScore(){

        score.setText(

                "🏆 SCORE\n\n"

                        +

                        "YOU : "

                        +

                        playerScore

                        +

                        "\n"

                        +

                        "COMPUTER : "

                        +

                        computerScore

        );

    }

    public void playAgain(View view){

        result.setText("");

    }

    public void exitGame(View view){

        AlertDialog.Builder builder =
                new AlertDialog.Builder(this);

        builder.setTitle(
                "Exit Game"
        );

        builder.setMessage(
                "Do you want to exit?"
        );

        builder.setPositiveButton(
                "YES",
                (d,w)->finish()
        );

        builder.setNegativeButton(
                "NO",
                null
        );

        builder.show();

    }

}