package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public void addUser(User user2) {
        if (userRepository.findByEmail(user2.getEmail()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "user already exists");
        }

        userRepository.save(user2);

    }

    public User updateUser(Long id, User user) {
        System.out.println(user.getEmail());
        System.out.println(user.getPassword());
        System.out.println(user.getName());

        User user2 = userRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "user not found"
                )
        );

        userRepository.findByEmail(user.getEmail()).ifPresent(
                user1 -> {
                    if (!user1.getId().equals(user.getId())) {
                        throw new ResponseStatusException(
                                HttpStatus.CONFLICT,
                                "Email already exists"
                        );
                    }
                }
        );


        user2.setName(user.getName());
        user2.setEmail(user.getEmail());
        user2.setPassword(user.getPassword());

        return userRepository.save(user2);
    }

    /*public void addUser(User user2) {
        System.out.println("Received user: " + user2.getEmail());

        if (userRepository.findByEmail(user2.getEmail()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "user already exists");
        }

        userRepository.save(user2);
        System.out.println("User saved successfully");

    }*/
    public void deleteUser(Long id) {
        userRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "user not found"
                )
        );
        userRepository.deleteById(id);
    }

}
