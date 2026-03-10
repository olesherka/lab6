package com.example.javaeelab5.dto.user;
import jakarta.validation.constraints.*;
public class UserRegistrationDto {
    @NotBlank(message="Username is required") @Size(min=3,max=100,message="Username must be between 3 and 100 characters")
    private String username;
    @NotBlank(message="Email is required") @Email(message="Email format is invalid") @Size(max=255,message="Email must be at most 255 characters")
    private String email;
    @NotBlank(message="Password is required") @Size(min=8,max=255,message="Password must be at least 8 characters")
    private String password;
    @NotNull(message="Age is required") @Min(value=18,message="Minimum allowed age is 18")
    private Integer age;
    public String getUsername(){return username;} public void setUsername(String username){this.username=username;}
    public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
    public String getPassword(){return password;} public void setPassword(String password){this.password=password;}
    public Integer getAge(){return age;} public void setAge(Integer age){this.age=age;}
}
