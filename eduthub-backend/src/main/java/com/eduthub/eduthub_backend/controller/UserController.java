package com.eduthub.eduthub_backend.controller;

import com.eduthub.eduthub_backend.component.User;
import com.eduthub.eduthub_backend.exceptions.ResourceNotFoundExceptions;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    List<User> userList = new ArrayList<>();

    public UserController() {

        userList.add(new User("U101", "Dharshini", "pass101"));
        userList.add(new User("U102", "Akshaya", "pass102"));
        userList.add(new User("U103", "Ram", "pass103"));
        userList.add(new User("U104", "Harini", "pass104"));
        userList.add(new User("U105", "Kumar", "pass105"));
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return new ResponseEntity<>(userList, HttpStatus.OK);
    }

    @GetMapping("{userId}")
    public ResponseEntity<User> getUser(@PathVariable("userId") String userId) {

        for (User user : userList) {
            if (user.getUserId().equalsIgnoreCase(userId)) {
                return new ResponseEntity<>(user, HttpStatus.OK);
            }
        }

        throw new ResourceNotFoundExceptions("User", "userId", userId);
    }

    @GetMapping("{userId}/query")
    public ResponseEntity<User> getUserByPathAndRequestParam(
            @PathVariable("userId") String userId,
            @RequestParam String username) {

        if (!userId.matches("[a-zA-Z0-9]+")) {
            throw new IllegalArgumentException("UserId contains special characters");
        }

        for (User user : userList) {
            if (user.getUserId().equalsIgnoreCase(userId)
                    && user.getUsername().equalsIgnoreCase(username)) {
                return new ResponseEntity<>(user, HttpStatus.OK);
            }
        }

        throw new ResourceNotFoundExceptions("User", "userId", userId);
    }

    @PostMapping("create")
    public ResponseEntity<User> createUser(@RequestBody User user) {

        userList.add(user);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @PutMapping("{userId}/update")
    public ResponseEntity<User> updatePassword(
            @PathVariable("userId") String userId,
            @RequestBody User newUser) {

        for (User user : userList) {
            if (user.getUserId().equalsIgnoreCase(userId)) {

                user.setPassword(newUser.getPassword());

                return new ResponseEntity<>(user, HttpStatus.ACCEPTED);
            }
        }

        throw new ResourceNotFoundExceptions("User", "userId", userId);
    }

    @DeleteMapping("{userId}/delete")
    public ResponseEntity<String> deleteUser(@PathVariable("userId") String userId) {

        for (User user : userList) {
            if (user.getUserId().equalsIgnoreCase(userId)) {

                userList.remove(user);

                return new ResponseEntity<>("User deleted successfully", HttpStatus.OK);
            }
        }

        throw new ResourceNotFoundExceptions("User", "userId", userId);
    }
}