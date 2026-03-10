package com.example.javaeelab5.dto.student;
import jakarta.validation.constraints.*;
public class StudentCreateDto {
    @NotBlank(message="First name is required") @Size(max=100, message="First name must be at most 100 characters")
    private String firstName;
    @NotBlank(message="Last name is required") @Size(max=100, message="Last name must be at most 100 characters")
    private String lastName;
    @NotBlank(message="Email is required") @Email(message="Email format is invalid") @Size(max=255, message="Email must be at most 255 characters")
    private String email;
    @NotNull(message="Age is required") @Min(value=16, message="Minimum age is 16")
    private Integer age;
    public String getFirstName(){return firstName;} public void setFirstName(String firstName){this.firstName=firstName;}
    public String getLastName(){return lastName;} public void setLastName(String lastName){this.lastName=lastName;}
    public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
    public Integer getAge(){return age;} public void setAge(Integer age){this.age=age;}
}
