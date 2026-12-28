package com.example.diceroller;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_DICE_NUMBER = "dice_number";
    private ImageView diceImage;
    private final Random random = new Random();
    private int currentDiceNumber = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        diceImage = findViewById(R.id.dice_image);
        Button rollButton = findViewById(R.id.roll_button);

        if (savedInstanceState != null) {
            currentDiceNumber = savedInstanceState.getInt(KEY_DICE_NUMBER, 1);
        }
        updateDiceImage(currentDiceNumber);

        rollButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rollDice();
            }
        });
    }

    private void rollDice() {
        currentDiceNumber = random.nextInt(6) + 1;
        updateDiceImage(currentDiceNumber);
    }

    private void updateDiceImage(int number) {
        int drawableResource;
        switch (number) {
            case 1:
                drawableResource = R.drawable.dice_1;
                break;
            case 2:
                drawableResource = R.drawable.dice_2;
                break;
            case 3:
                drawableResource = R.drawable.dice_3;
                break;
            case 4:
                drawableResource = R.drawable.dice_4;
                break;
            case 5:
                drawableResource = R.drawable.dice_5;
                break;
            default:
                drawableResource = R.drawable.dice_6;
                break;
        }
        diceImage.setImageResource(drawableResource);
        diceImage.setContentDescription(getString(R.string.dice_image_description) + " " + number);
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_DICE_NUMBER, currentDiceNumber);
    }
}