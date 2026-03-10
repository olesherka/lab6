package com.example.javaeelab5.exception;
public class StudentNotFoundException extends RuntimeException { public StudentNotFoundException(Long id){ super("Student with id " + id + " not found"); } }
