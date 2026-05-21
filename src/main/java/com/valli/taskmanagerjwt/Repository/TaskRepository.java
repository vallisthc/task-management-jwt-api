package com.valli.taskmanagerjwt.Repository;

import com.valli.taskmanagerjwt.Entity.TaskEntity;
import com.valli.taskmanagerjwt.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository <TaskEntity,Integer>{
    List<TaskEntity> findByUser(UserEntity email);
}
