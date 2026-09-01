package org.example;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        List<Student> studentsList = new ArrayList<>();

        studentsList.add(new Student("Артем","AQA-1",1,List.of(4,5,4,3)));
        studentsList.add(new Student("Иван","AQA-1",1,List.of(2,4,2,3)));
        studentsList.add(new Student("Катя","AQA-1",1,List.of(3,3,3,3)));
        studentsList.add(new Student("Егор","AQA-1",1,List.of(4,4,2,3)));

        removeLowPerformingStudents(studentsList);

        promoteStudentsToNextCourse(studentsList);

        Set<Student> studentsSet = new HashSet<>(studentsList);
        System.out.println("Студенты на курсе: ");
        printStudents(studentsSet, 2);



        //Создание справочника и вывод на экран результатов поиска:
        /*
        Phonebook phonebook = new Phonebook();

        phonebook.add("Иванов", "+7-911-111-22-33");
        phonebook.add("Петров", "+7-911-444-55-66");
        phonebook.add("Иванов", "+7-911-555-66-77");

        System.out.println("Номера Иванова: " + phonebook.get("Иванов"));

        System.out.println("Номера Петрова: " + phonebook.get("Петров"));
        */
    }
    public static void removeLowPerformingStudents(List<Student> students) {
        students.removeIf(student -> student.averageScore() < 3.0);
    }

    public static void promoteStudentsToNextCourse(List<Student> students) {
        for (Student student : students) {
            student.incrementCourse();
        }
    }

    public static void printStudents(Set<Student> students, int course) {
        for (Student student : students) {
            if (student.getCourse() == course) {
                System.out.println(student.getName());
            }
        }
    }
}