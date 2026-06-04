package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {

		SpringApplication.run(DemoApplication.class, args);

		Pencil p = new Pencil();
		Writer w = new Writer(p);
		w.work();

		Pen pen = new Pen();
		Student s = new Student(pen);
		s.study();
	}
}