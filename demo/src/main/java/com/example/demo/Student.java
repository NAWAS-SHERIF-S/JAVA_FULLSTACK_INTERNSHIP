package com.example.demo;

public class Student {

    private Pen pen;

    public Student(Pen pen) {
        this.pen = pen;
    }

    public void study() {
        System.out.println("I am doing Engineering");
        pen.write();
    }
}