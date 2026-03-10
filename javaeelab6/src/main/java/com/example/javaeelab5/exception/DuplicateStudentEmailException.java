package com.example.javaeelab5.exception;
public class DuplicateStudentEmailException extends RuntimeException { public DuplicateStudentEmailException(String email){ super("Student email already exists: " + email); } }
