package com.valli.taskmanagerjwt.Service;

import com.valli.taskmanagerjwt.DTO.LoginRequestDTO;
import com.valli.taskmanagerjwt.DTO.UserRequestDTO;
import com.valli.taskmanagerjwt.Entity.UserEntity;
import com.valli.taskmanagerjwt.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserRepository userrep;

    @Autowired
    BCryptPasswordEncoder passwordEncoder;

    @Autowired
    JWTService jwtserv;

    //================ register ======================//

    public String registeruser(UserRequestDTO body)
    {

        Optional<UserEntity> exuser = userrep.findByEmail(body.getEmail());

        if(exuser.isPresent())
        {
            return "User is already present! try another email";
        }
        UserEntity use1 = new UserEntity();

        use1.setName(body.getName());

        use1.setEmail(body.getEmail());
        use1.setPassword(passwordEncoder.encode(body.getPassword()));

        userrep.save(use1);

        return "User Registered Sucessfully!";

    }

    //================ Login =======================//

    public String loginuser( LoginRequestDTO body)
    {
        Optional<UserEntity> use1= userrep.findByEmail(body.getEmail());

        if(use1.isEmpty())
        {
            return "Email not Fond!";
        }
       UserEntity user= use1.get();
        boolean passwordmatch= passwordEncoder.matches( body.getPassword(),user.getPassword());

        if(!passwordmatch)
        {
            return "Invalid password";
        }

        String token = jwtserv.generateToken(user.getEmail());

        return  token;

       // return  "Login Sucessful";

    }
}
