package com.example.javaeelab5.entity;
import jakarta.persistence.*;
@Entity
@Table(name="users", uniqueConstraints=@UniqueConstraint(name="uk_user_email", columnNames="email"))
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, length=100, unique=true) private String username;
    @Column(nullable=false, length=255, unique=true) private String email;
    @Column(nullable=false, length=255) private String password;
    @Column(nullable=false) private Integer age;
    public Long getId(){ return id; } public void setId(Long id){ this.id=id; }
    public String getUsername(){ return username; } public void setUsername(String username){ this.username=username; }
    public String getEmail(){ return email; } public void setEmail(String email){ this.email=email; }
    public String getPassword(){ return password; } public void setPassword(String password){ this.password=password; }
    public Integer getAge(){ return age; } public void setAge(Integer age){ this.age=age; }
}
