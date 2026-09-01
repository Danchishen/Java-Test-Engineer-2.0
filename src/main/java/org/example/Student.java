package org.example;
import java.util.ArrayList;
import java.util.List;

public class Student {
    private String name;
    private String group;
    private int course;
    private List<Integer> grades = new ArrayList<>();

    public Student(String name, String group, int course, List<Integer> grades){
        this.name = name;
        this.group = group;
        this.course = course;
        this.grades = grades;
    }

    public double averageScore(){
        double averge =0;
        for (int i=0; i<grades.size();i++){
            averge += grades.get(i);
        }
        averge /=grades.size();
        return averge;
    }
    public String getName() {
        return name;
    }

    public int getCourse() {
        return course;
    }

    public void incrementCourse() {
        this.course++;
    }

}
