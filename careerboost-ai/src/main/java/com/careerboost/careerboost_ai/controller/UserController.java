package com.careerboost.careerboost_ai.controller;

import com.careerboost.careerboost_ai.entity.User;
import com.careerboost.careerboost_ai.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {


    @Autowired
    private UserRepository userRepository;

    @PostMapping("/register")
    public User registerUser(@RequestBody User user)
    {
        return userRepository.save(user);
    }

    @GetMapping("/all")
    public List<User> getUsers()
    {
        return userRepository.findAll();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id)
    {
        return userRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public String deleteById(@PathVariable Long id)
    {
        userRepository.deleteById(id);

        return "User deleted successfully...";
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id,@RequestBody User updateUser)
    {
        User existingUser = userRepository.findById(id).orElse(null);

        if(existingUser!=null) {

            existingUser.setName(updateUser.getName());
            existingUser.setEmail(updateUser.getEmail());
            existingUser.setPassword(updateUser.getPassword());
            return userRepository.save(existingUser);
        }
        return null;
        }
    }


