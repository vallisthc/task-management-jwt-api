package com.valli.taskmanagerjwt.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data

public class TaskDTO {

    @NotBlank(message = "Title is required")
    private String title;
    @NotBlank(message = "Description id required")
    private String description;
  //  @NotBlank(message = "Give me the hint of completion")
    private boolean  completed;
}
