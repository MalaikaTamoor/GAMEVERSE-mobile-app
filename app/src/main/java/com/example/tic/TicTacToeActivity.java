package com.example.tic;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class TicTacToeActivity extends AppCompatActivity {

    Button[] btn = new Button[9];

    TextView turn;
    TextView winner;
    TextView score;

    boolean playWithComputer=false;

    int player1Score=0;
    int player2Score=0;
    int drawScore=0;

    int countTurns=0;

    int gameOver=0;

    int cellFilled[]={
            0,0,0,
            0,0,0,
            0,0,0
    };

    int board[][]={
            {0,0,0},
            {0,0,0},
            {0,0,0}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState){

        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_tic_tac_toe
        );

        btn[0]=findViewById(R.id.b00);
        btn[1]=findViewById(R.id.b01);
        btn[2]=findViewById(R.id.b02);

        btn[3]=findViewById(R.id.b10);
        btn[4]=findViewById(R.id.b11);
        btn[5]=findViewById(R.id.b12);

        btn[6]=findViewById(R.id.b20);
        btn[7]=findViewById(R.id.b21);
        btn[8]=findViewById(R.id.b22);

        turn=
                findViewById(
                        R.id.turn
                );

        winner=
                findViewById(
                        R.id.winner
                );

        score=
                findViewById(
                        R.id.score
                );

        updateScore();

        askGameMode();

    }

    private void askGameMode(){

        AlertDialog.Builder builder=
                new AlertDialog.Builder(this);

        builder.setTitle(
                "Choose Mode"
        );

        String[] mode={

                "👥 Player vs Player",

                "🤖 Play with Computer"

        };

        builder.setItems(
                mode,
                (d,w)->{

                    playWithComputer=
                            w==1;

                    resetBoard();

                }
        );

        builder.show();

    }

    public void doingTurn(View v){

        if(gameOver==1)
            return;

        int index=-1;

        for(
                int i=0;
                i<9;
                i++
        ){

            if(
                    btn[i]
                            .getId()
                            ==
                            v.getId()
            ){

                index=i;

                break;

            }

        }

        if(
                cellFilled[index]
                        ==
                        1
        )

            return;

        Button b=
                (Button)v;

        if(
                countTurns%2
                        ==
                        0
        ){

            b.setText("X");

            board
                    [index/3]
                    [index%3]
                    =1;

        }

        else{

            b.setText("O");

            board
                    [index/3]
                    [index%3]
                    =2;

        }

        cellFilled[index]=1;

        countTurns++;

        updateTurn();

        if(
                checkWinner()
        )
            return;

        if(
                playWithComputer
                        &&
                        countTurns%2
                                !=0
        ){

            computerMove();

        }

    }

    private void computerMove(){

        while(true){

            int move=
                    (int)
                            (
                                    Math.random()
                                            *9
                            );

            if(
                    cellFilled[move]
                            ==
                            0
            ){

                btn[move]
                        .performClick();

                break;

            }

        }

    }

    private boolean checkWinner(){

        for(
                int i=0;
                i<3;
                i++
        ){

            if(
                    board[i][0]!=0
                            &&
                            board[i][0]
                                    ==
                                    board[i][1]
                            &&
                            board[i][1]
                                    ==
                                    board[i][2]
            ){

                showWinner();

                return true;

            }

            if(
                    board[0][i]!=0
                            &&
                            board[0][i]
                                    ==
                                    board[1][i]
                            &&
                            board[1][i]
                                    ==
                                    board[2][i]
            ){

                showWinner();

                return true;

            }

        }

        if(
                board[0][0]!=0
                        &&
                        board[0][0]
                                ==
                                board[1][1]
                        &&
                        board[1][1]
                                ==
                                board[2][2]
        ){

            showWinner();

            return true;

        }

        if(
                board[0][2]!=0
                        &&
                        board[0][2]
                                ==
                                board[1][1]
                        &&
                        board[1][1]
                                ==
                                board[2][0]
        ){

            showWinner();

            return true;

        }

        if(
                countTurns
                        ==
                        9
        ){

            drawScore++;

            winner.setText(
                    "🤝 Draw"
            );

            updateScore();

            gameOver=1;

            return true;

        }

        return false;

    }

    private void showWinner(){

        gameOver=1;

        if(
                countTurns%2
                        ==
                        1
        ){

            player1Score++;

            winner.setText(
                    "🎉 Player 1 Wins"
            );

        }

        else{

            player2Score++;

            if(
                    playWithComputer
            ){

                winner.setText(
                        "🤖 Computer Wins"
                );

            }

            else{

                winner.setText(
                        "🎉 Player 2 Wins"
                );

            }

        }

        updateScore();

    }

    private void updateTurn(){

        if(
                countTurns%2
                        ==
                        0
        ){

            turn.setText(
                    "Player 1 Turn"
            );

        }

        else{

            if(
                    playWithComputer
            ){

                turn.setText(
                        "Computer Turn"
                );

            }

            else{

                turn.setText(
                        "Player 2 Turn"
                );

            }

        }

    }

    private void updateScore(){

        score.setText(

                "🏆 SCORE\n\n"

                        +

                        "P1 : "

                        +

                        player1Score

                        +

                        "\n"

                        +

                        (
                                playWithComputer
                                        ?
                                        "Computer"
                                        :
                                        "P2"
                        )

                        +

                        " : "

                        +

                        player2Score

                        +

                        "\nDraw : "

                        +

                        drawScore

        );

    }

    public void playAgain(View v){

        askGameMode();

    }

    private void resetBoard(){

        countTurns=0;

        gameOver=0;

        for(int i=0;i<9;i++){

            cellFilled[i]=0;

            btn[i].setText("");

        }

        for(int i=0;i<3;i++){

            for(int j=0;j<3;j++){

                board[i][j]=0;

            }

        }

        winner.setText("");

        turn.setText(
                "Player 1 Turn"
        );

    }

    public void exitGame(View v){

        finish();

    }

}