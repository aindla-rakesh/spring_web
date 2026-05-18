package com.web.app.controller;

import com.web.app.entity.Users;
import com.web.app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class WebController {

    @Autowired
    public UserService service;

    @GetMapping("/welcome")
    public String wecome() {
        return "welcome";
    }

    @GetMapping("/getUsers")
    public List<Users> getAllUsers() {
        return service.getAllUsers();
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<Users> getUserById(@PathVariable Integer id) {
        return service.getUserById(id);
    }

    @PostMapping("/createUser")
    public Users createUser(@RequestBody Users user) {
        System.out.println("create user");
        return service.saveUser(user);
    }


    @PutMapping("/updateUser/{id}")
    public ResponseEntity<?> updateUser(@RequestBody Users userDetails,
                                        @PathVariable Integer id) {
        try {
            ResponseEntity<?> updatedUser = service.updateUser(userDetails, id);
            return ResponseEntity.ok(updatedUser);
        } catch (RuntimeException ex) {
            return ResponseEntity.status(404).body(ex.getMessage());
        }

    }

    @DeleteMapping("/deleteUser/{id}")
    public ResponseEntity<?> deleteUserById(@RequestBody Users userDetails,
                                            @PathVariable Integer id) {
    }

}


