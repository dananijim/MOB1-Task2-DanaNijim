package com.example.lemonade;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_STATE = "lemonade_state";
    private static final String KEY_SQUEEZE_COUNT = "squeeze_count";

    private static final int STATE_SELECT = 1;
    private static final int STATE_SQUEEZE = 2;
    private static final int STATE_DRINK = 3;
    private static final int STATE_RESTART = 4;

    private int currentState = STATE_SELECT;
    private int squeezeCount = 0;

    private ImageView lemonImage;
    private TextView textAction;
    private final Random random = new Random();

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

        lemonImage = findViewById(R.id.image_lemon_state);
        textAction = findViewById(R.id.text_action);

        if (savedInstanceState != null) {
            currentState = savedInstanceState.getInt(KEY_STATE, STATE_SELECT);
            squeezeCount = savedInstanceState.getInt(KEY_SQUEEZE_COUNT, 0);
        }

        updateUI();

        lemonImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleLemonClick();
            }
        });
    }

    private void handleLemonClick() {
        switch (currentState) {
            case STATE_SELECT:
                currentState = STATE_SQUEEZE;
                squeezeCount = random.nextInt(3) + 2; // عدد عشوائي من 2 إلى 4 ضغطات
                break;

            case STATE_SQUEEZE:
                squeezeCount--;
                if (squeezeCount <= 0) {
                    currentState = STATE_DRINK;
                }
                break;

            case STATE_DRINK:
                currentState = STATE_RESTART;
                break;

            case STATE_RESTART:
                currentState = STATE_SELECT;
                break;
        }
        updateUI();
    }

    private void updateUI() {
        switch (currentState) {
            case STATE_SELECT:
                lemonImage.setImageResource(R.drawable.lemon_tree);
                textAction.setText(R.string.lemon_select);
                break;

            case STATE_SQUEEZE:
                lemonImage.setImageResource(R.drawable.lemon_squeeze);
                textAction.setText(R.string.lemon_squeeze);
                break;

            case STATE_DRINK:
                lemonImage.setImageResource(R.drawable.lemon_drink);
                textAction.setText(R.string.lemon_drink);
                break;

            case STATE_RESTART:
                lemonImage.setImageResource(R.drawable.lemon_restart);
                textAction.setText(R.string.lemon_empty_glass);
                break;
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_STATE, currentState);
        outState.putInt(KEY_SQUEEZE_COUNT, squeezeCount);
    }
}