package com.example.tipcalculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.switchmaterial.SwitchMaterial;

import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText billAmountEdit;
    private EditText tipPercentEdit;
    private SwitchMaterial roundUpSwitch;
    private TextView tipResult;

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

        billAmountEdit = findViewById(R.id.bill_amount_edit);
        tipPercentEdit = findViewById(R.id.tip_percent_edit);
        roundUpSwitch = findViewById(R.id.round_up_switch);
        tipResult = findViewById(R.id.tip_result);

        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTip();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        billAmountEdit.addTextChangedListener(watcher);
        tipPercentEdit.addTextChangedListener(watcher);

        roundUpSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                calculateTip();
            }
        });

        calculateTip();
    }

    private void calculateTip() {
        String billText = billAmountEdit.getText().toString().trim();
        String percentText = tipPercentEdit.getText().toString().trim();

        double billAmount = 0.0;
        double tipPercent = 0.0;

        try {
            if (!billText.isEmpty()) {
                billAmount = Double.parseDouble(billText);
            }
            if (!percentText.isEmpty()) {
                tipPercent = Double.parseDouble(percentText);
            }
        } catch (NumberFormatException e) {
            billAmount = 0.0;
            tipPercent = 0.0;
        }

        double tip = (tipPercent / 100.0) * billAmount;

        if (roundUpSwitch.isChecked()) {
            tip = Math.ceil(tip);
        }

        String formattedTip = NumberFormat.getCurrencyInstance(Locale.US).format(tip);
        tipResult.setText(getString(R.string.tip_amount, formattedTip));
    }
}