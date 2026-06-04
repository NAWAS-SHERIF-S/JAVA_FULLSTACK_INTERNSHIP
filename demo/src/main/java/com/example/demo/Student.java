package com.example.demo;

public class Student {

    private WritingTool pen;

    public Student(WritingTool pen) {
        this.pen = pen;
    }

    public void study() {
        System.out.println("I am doing Engineering");
        pen.write();
    }
}