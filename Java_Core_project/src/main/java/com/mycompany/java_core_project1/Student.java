package com.mycompany.java_core_project1;

public class Student {
    private String id;
    private String name;
    private int age;
    private double score;

    public Student(String id, String name, int age, double score) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.score = score;
    }

    public String getRank() {
        if (score >= 8.0) {
            return "Good";
        } else if (score >= 6.5) {
            return "Fair";
        } else if (score >= 5.0) {
            return "Average";
        } else {
            return "Weak";
        }
    }

    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Score: " + score);
        System.out.println("Rank: " + getRank());
        System.out.println("--------------------");
    }
}