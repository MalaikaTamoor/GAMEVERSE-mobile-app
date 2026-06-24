package com.example.tic;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState){

        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_main
        );

    }

    public void openTic(View v){

        startActivity(

                new Intent(
                        this,
                        TicTacToeActivity.class
                )

        );

    }

    public void openRPS(View v){

        startActivity(

                new Intent(
                        this,
                        RPSActivity.class
                )

        );

    }

    public void openAbout(View v){

        startActivity(

                new Intent(
                        this,
                        AboutActivity.class
                )

        );

    }

    public void exitApp(View v){

        finish();

    }

}