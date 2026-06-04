package com.example.demo;

public class Writer {

    private Pencil pencil;

    public Writer(Pencil pencil) {
        this.pencil = pencil;
    }

    public void work() {
        System.out.println("I am writing notes");
        pencil.write();
    }
}