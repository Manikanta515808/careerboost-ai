package com.careerboost.careerboost_ai.service;

import com.careerboost.careerboost_ai.entity.User;
import com.careerboost.careerboost_ai.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private  UserRepository userRepository;

    // Register user
    public User registerUser(User user)
    {
        return userRepository.save(user);
    }

    // get All user
    public List<User> getAllUsers()
    {
        return userRepository.findAll();
    }

    // get User By id
    public User getUserById(Long id)
    {
       return userRepository.findById(id).orElse(null);
    }

    // delete by id
    public String deleteUser(Long id) {

        userRepository.deleteById(id);

        return "User deleted successfully";
    }

    // Update User
    public User updateUser(Long id, User updatedUser) {

        User existingUser = userRepository.findById(id).orElse(null);

        if (existingUser != null) {

            existingUser.setName(updatedUser.getName());
            existingUser.setEmail(updatedUser.getEmail());
            existingUser.setPassword(updatedUser.getPassword());

            return userRepository.save(existingUser);
        }

        return null;
    }
}
