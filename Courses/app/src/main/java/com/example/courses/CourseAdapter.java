package com.example.courses;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {

    private final Context context;
    private final List<CourseTopic> topics;

    public CourseAdapter(Context context, List<CourseTopic> topics) {
        this.context = context;
        this.topics = topics;
    }

    public static class CourseViewHolder extends RecyclerView.ViewHolder {
        public final ImageView imageView;
        public final TextView titleView;
        public final TextView countView;

        public CourseViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.course_image);
            titleView = itemView.findViewById(R.id.course_title);
            countView = itemView.findViewById(R.id.course_count);
        }
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.course_item, parent, false);
        return new CourseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        CourseTopic topic = topics.get(position);
        holder.titleView.setText(context.getString(topic.getTitleResourceId()));
        holder.countView.setText(topic.getCourseCount() + " courses");
        holder.imageView.setImageResource(topic.getImageResourceId());
    }

    @Override
    public int getItemCount() {
        return topics.size();
    }
}