package com.example.javaeelab5.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name="students", uniqueConstraints=@UniqueConstraint(name="uk_student_email", columnNames="email"))
public class Student {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(name="first_name", nullable=false, length=100) private String firstName;
    @Column(name="last_name", nullable=false, length=100) private String lastName;
    @Column(nullable=false, unique=true, length=255) private String email;
    @Column(nullable=false) private Integer age;
    @Column(name="created_at", nullable=false, updatable=false) private LocalDateTime createdAt;
    @PrePersist public void prePersist(){ this.createdAt = LocalDateTime.now(); }
    public Long getId(){ return id; } public void setId(Long id){ this.id=id; }
    public String getFirstName(){ return firstName; } public void setFirstName(String firstName){ this.firstName=firstName; }
    public String getLastName(){ return lastName; } public void setLastName(String lastName){ this.lastName=lastName; }
    public String getEmail(){ return email; } public void setEmail(String email){ this.email=email; }
    public Integer getAge(){ return age; } public void setAge(Integer age){ this.age=age; }
    public LocalDateTime getCreatedAt(){ return createdAt; } public void setCreatedAt(LocalDateTime createdAt){ this.createdAt=createdAt; }
}
