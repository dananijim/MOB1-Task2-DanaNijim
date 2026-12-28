package com.example.affirmations;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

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

        List<Affirmation> myDataset = new ArrayList<>();
        myDataset.add(new Affirmation(R.string.affirmation_1, R.drawable.aff_1));
        myDataset.add(new Affirmation(R.string.affirmation_2, R.drawable.aff_2));
        myDataset.add(new Affirmation(R.string.affirmation_3, R.drawable.aff_3));
        myDataset.add(new Affirmation(R.string.affirmation_4, R.drawable.aff_4));
        myDataset.add(new Affirmation(R.string.affirmation_5, R.drawable.aff_5));
        myDataset.add(new Affirmation(R.string.affirmation_6, R.drawable.aff_6));

        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new AffirmationAdapter(this, myDataset));
        recyclerView.setHasFixedSize(true);
    }
}