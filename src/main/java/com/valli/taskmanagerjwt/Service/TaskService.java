package com.valli.taskmanagerjwt.Service;

import com.valli.taskmanagerjwt.DTO.TaskDTO;
import com.valli.taskmanagerjwt.Entity.TaskEntity;
import com.valli.taskmanagerjwt.Entity.UserEntity;
import com.valli.taskmanagerjwt.Repository.TaskRepository;
import com.valli.taskmanagerjwt.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    @Autowired
    TaskRepository taskrep;

    @Autowired
    UserRepository userep;

    public String createtask(TaskDTO body)
    {

        Authentication auth= SecurityContextHolder.getContext().getAuthentication();

        String email= auth.getName();

        UserEntity user = userep.findByEmail(email).orElse(null);

        if(user==null)
        {
            return  "Invalid user for assign the task";
        }
        TaskEntity task = new TaskEntity();

        task.setTitle(body.getTitle());
        task.setDescription(body.getDescription());
        task.setUser(user);
        task.setCompleted(body.isCompleted());taskrep.save(task);
        return "Task saved sucessfully!";

    }

    //============== get allthe task ================//

    public List<TaskEntity> getalltasks()
    {
        return taskrep.findAll();
    }

    //================= get one task =============//
    public ResponseEntity<?> getonetask(int id)
    {
       // return

          TaskEntity t=taskrep.findById(id).orElse(null);

          if(t==null)
          {
              return ResponseEntity.status(200).body("User Not Found by this id : "+id);
          }

          return ResponseEntity.status(200).body(t);
    }

    //================= update task ===========//
    public  ResponseEntity<?> updatetask(int id, TaskDTO body)
    {
        TaskEntity t = taskrep.findById(id).orElse(null);

        if(t==null)
        {
            return  ResponseEntity.status(200).body("User not found by this id : "+id);
        }

        t.setDescription(body.getDescription());
        t.setTitle(body.getTitle());
        t.setCompleted(body.isCompleted());

        taskrep.save(t);

        return  ResponseEntity.status(200).body("Task Saved Sucessfully!");
    }
    //============ deletetask =================//

    public ResponseEntity<?> deletetask(int id)
    {
        TaskEntity t= taskrep.findById(id).orElse(null);

        if(t ==null)
        {
            return  ResponseEntity.status(200).body("Task not found by this is id : "+id);
        }
       taskrep.deleteById(id);

        return  ResponseEntity.status(200).body("Task Deeleted Sucessfully!");
    }

    //================= find by user auth =====================//
    public ResponseEntity<?> findbyauthtask()
    {

        Authentication auth =SecurityContextHolder.getContext().getAuthentication();
        String email= auth.getName();

        UserEntity user = userep.findByEmail(email).orElse(null);

        if(user == null)
        {
          return   ResponseEntity.status(200).body("User not found by his auth");
        }

      List<TaskEntity> task= taskrep.findByUser(user);

      if(task.isEmpty())
      {
        return   ResponseEntity.status(200).body("Task not assigned for this auth");
      }

      return ResponseEntity.status(200).body(task);
    }
}
