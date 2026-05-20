package com.example.jparelationalexcercise.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name must not be empty")
    @Column(columnDefinition = "varchar(20)", nullable = false)
    private String name;

    @NotNull(message = "Age must not be null")
    @Min(value = 18, message = "age must be more than 18")
    @Column(columnDefinition = "int", nullable = false)
    private Integer age;

    @Email(message = "Invalid email")
    @Column(columnDefinition = "varchar(20)", nullable = false, unique = true)
    private String email;

    @NotNull(message = "Salary must not be null")
    @Positive(message = "Salary must be positive number")
    @Column(columnDefinition = "double", nullable = false)
    private Double salary;

    @OneToOne(mappedBy = "teacher", cascade = CascadeType.ALL, orphanRemoval = true)
    private Address address;
}
