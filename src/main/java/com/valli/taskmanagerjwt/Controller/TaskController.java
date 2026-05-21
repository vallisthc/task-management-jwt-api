package com.valli.taskmanagerjwt.Controller;

import com.valli.taskmanagerjwt.DTO.TaskDTO;
import com.valli.taskmanagerjwt.Entity.TaskEntity;
import com.valli.taskmanagerjwt.Service.TaskService;
import jakarta.validation.Valid;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Data
@RequestMapping("/Task")
public class TaskController {

    @Autowired
    TaskService taskserv;

    //============= insert task ================//

    @PostMapping
    public String createtask(@Valid @RequestBody TaskDTO body)
    {
        return  taskserv.createtask(body);
    }

    //============== getalltask ===================//

    @GetMapping
    public List<TaskEntity> getalltasks()
    {
      return   taskserv.getalltasks();
    }

    //================== getbyid==============//
    @GetMapping("/{id}")
    public ResponseEntity<?> getonetask(@PathVariable int id)
    {
        return taskserv.getonetask(id);
    }
   //========================= putmaping =====================//
    @PutMapping("/{id}")
    public ResponseEntity<?> updatetask(@PathVariable int id,@Valid @RequestBody TaskDTO body)
    {
        return taskserv.updatetask(id,body);
    }

    //======================= deletemapping =====================//
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletetask(@PathVariable int id)
    {
       return  taskserv.deletetask(id);
    }

    //==================== getbyauth ====================//
    @GetMapping("/authtask")
    public ResponseEntity<?> gettaskbyauth()
    {
        return  taskserv.findbyauthtask();
    }

}
