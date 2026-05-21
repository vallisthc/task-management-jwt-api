package com.valli.taskmanagerjwt.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserRequestDTO {
    @NotBlank(message = "message is required")
    private String name;
    @NotBlank(message  ="Email is requird!")
    @Email(message = "Invalid EmailAddress")
    private String email;
    @NotBlank(message = "Password is required")
    private String password;
}
