package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Course;
import java.util.ArrayList;

public class CourseRepository {
    private ArrayList<Course> courses;

    public CourseRepository() {
        this.courses = new ArrayList<>();
    }

    public void save(Course course) {
        courses.add(course);
    }

    public ArrayList<Course> findAll() {
        return courses;
    }

    public Course findById(int id) {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        return null;
    }

    public boolean deleteById(int id) {
        return courses.removeIf(course -> course.getId() == id);
    }
}
