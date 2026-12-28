package com.example.courses;

public class CourseTopic {
    private final int titleResourceId;
    private final int courseCount;
    private final int imageResourceId;

    public CourseTopic(int titleResourceId, int courseCount, int imageResourceId) {
        this.titleResourceId = titleResourceId;
        this.courseCount = courseCount;
        this.imageResourceId = imageResourceId;
    }

    public int getTitleResourceId() {
        return titleResourceId;
    }

    public int getCourseCount() {
        return courseCount;
    }

    public int getImageResourceId() {
        return imageResourceId;
    }
}