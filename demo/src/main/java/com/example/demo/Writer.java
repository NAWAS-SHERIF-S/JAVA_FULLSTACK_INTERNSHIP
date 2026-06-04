package com.example.demo;

public class Writer {

    private WritingTool pencil;

    public Writer(WritingTool pencil) {
        this.pencil = pencil;
    }

    public void work() {
        System.out.println("I am writing notes");
        pencil.write();
    }
}