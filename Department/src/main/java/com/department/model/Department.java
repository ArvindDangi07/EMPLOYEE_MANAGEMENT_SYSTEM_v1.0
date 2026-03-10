package com.department.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String departmentId;   // DEPT101

    @NotBlank(message = "*Department Name must be required")
    private String departmentName;
    private String departmentHead;

    @NotBlank(message = "*Organization Id must be required")
    private String organizationId;
}
