package com.example.courses;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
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

        List<CourseTopic> topics = new ArrayList<>();
        topics.add(new CourseTopic(R.string.architecture, 58, R.drawable.course_architecture));
        topics.add(new CourseTopic(R.string.business, 78, R.drawable.course_business));
        topics.add(new CourseTopic(R.string.culinary, 118, R.drawable.course_culinary));
        topics.add(new CourseTopic(R.string.design, 423, R.drawable.course_design));
        topics.add(new CourseTopic(R.string.drawing, 326, R.drawable.course_drawing));
        topics.add(new CourseTopic(R.string.fashion, 92, R.drawable.course_fashion));
        topics.add(new CourseTopic(R.string.film, 165, R.drawable.course_film));
        topics.add(new CourseTopic(R.string.photography, 321, R.drawable.course_photography));

        RecyclerView recyclerView = findViewById(R.id.courses_recycler_view);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerView.setAdapter(new CourseAdapter(this, topics));
        recyclerView.setHasFixedSize(true);
    }
}