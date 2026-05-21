package com.valli.taskmanagerjwt.Controller;

import com.valli.taskmanagerjwt.DTO.LoginRequestDTO;
import com.valli.taskmanagerjwt.DTO.UserRequestDTO;
import com.valli.taskmanagerjwt.Service.UserService;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@Getter@Setter
@RequestMapping("/Register")
public class UserController {

    @Autowired
    UserService userser;

    //+++++++++++++++ postmapping +++++++++++++++//

    //============== postmapping =================//
    @PostMapping
    public String registeruser(@Valid @RequestBody UserRequestDTO body)
    {
        return userser.registeruser(body);
    }
   //===============  login user ================//
    @GetMapping
    public String loginser(@Valid @RequestBody LoginRequestDTO body)
    {
        return userser.loginuser(body);
    }
}
