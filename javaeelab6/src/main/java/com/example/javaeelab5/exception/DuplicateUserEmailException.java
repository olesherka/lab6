package com.example.javaeelab5.exception;
public class DuplicateUserEmailException extends RuntimeException { public DuplicateUserEmailException(String email){ super("User email already exists: " + email); } }
