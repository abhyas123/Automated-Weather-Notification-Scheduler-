package Schedule.example.alert.controller;


import Schedule.example.alert.entity.User;
import Schedule.example.alert.repository.Repository;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private Repository userRepository;


    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
        return userRepository.save(user);
    }
}

