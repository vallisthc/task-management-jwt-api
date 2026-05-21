package com.valli.taskmanagerjwt.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter@Setter
@Table(name="user")
@Data
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @NotBlank(message  ="Name ids required")
    private String name;
    @Column(unique = true)
    @NotBlank(message = "Email isrequired")
    @Email(message = "Invalid Email Addresss")
    private String email;
    @NotBlank(message = "Password is required")
    private String password;
    @OneToMany(mappedBy = "user")
    private List<TaskEntity> tasks;

}
