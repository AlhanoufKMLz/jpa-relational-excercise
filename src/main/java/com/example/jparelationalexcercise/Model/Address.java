package com.example.jparelationalexcercise.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "customer_profile")
public class Address {

    @Id
    private Integer id;

    @NotEmpty(message = "Area must not be empty")
    @Column(columnDefinition = "varchar(20)", nullable = false, unique = true)
    private String area;

    @NotEmpty(message = "Street must not be empty")
    @Column(columnDefinition = "varchar(20)", nullable = false)
    private String street;

    @NotNull(message = "Building number must not be null")
    @Column(columnDefinition = "int", nullable = false)
    private Integer buildingNumber;

    @OneToOne
    @MapsId
    @JoinColumn(name = "teacher_id")
    @JsonIgnore
    private Teacher teacher;
}
