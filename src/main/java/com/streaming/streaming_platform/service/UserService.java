package com.streaming.streaming_platform.service;

import com.streaming.streaming_platform.model.User;
import com.streaming.streaming_platform.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;


    public List<User>getAllUsers(){
        return userRepository.findAll();
    }

    public ResponseEntity<User> updateUser(Long id, User user) {
        User existingUser = userRepository.findById(id).orElse(null);

        if (existingUser == null) {
            return ResponseEntity.notFound().build();
        }

        existingUser.setUsername(user.getUsername());
        existingUser.setEmail(user.getEmail());

        User updatedUser = userRepository.save(existingUser);
        return ResponseEntity.ok(updatedUser);

    }


    public User createUser(User user) {
        return userRepository.save(user);
    }

    public ResponseEntity<User> getUserById(Long id) {

        return ResponseEntity.ok(userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found with id " + id)));
    }

    public void deletUser(Long id) {

        userRepository.deleteById(id);
    }



}

