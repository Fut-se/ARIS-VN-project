package com.mycompany.java_core_project1;

public class Main {
    public static void main(String[] args) {
        Student student1 = new Student("SV001", "Nguyen Van A", 20, 8.5);
        Student student2 = new Student("SV002", "Tran Thi B", 21, 6.8);
        Student student3 = new Student("SV003", "Le Van C", 19, 4.5);

        student1.displayInfo();
        student2.displayInfo();
        student3.displayInfo();
    }
}