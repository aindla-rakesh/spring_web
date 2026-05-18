package com.web.app.service;

import com.web.app.entity.Users;
import com.web.app.excception.UserNotFoundException;
import com.web.app.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserRepository repository;

    public List<Users> getAllUsers()
    {
        List<Users> users = repository.findAll();
        users.forEach(u -> System.out.println(u.getPhoneNo()));
        return users;
    }

    public ResponseEntity<Users> getUserById(Integer id) {
        Users user = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
        return ResponseEntity.ok(user);
    }

    public Users saveUser(Users user) {
        return repository.save(user);
    }

    public ResponseEntity<?> updateUser(Users userDetails, Integer id) {

        Optional<Users> optionalUser = repository.findById(id);

        if (!optionalUser.isPresent()) {
            return ResponseEntity.status(404)
                    .body("User not found");
        }

        Users user = optionalUser.get(); // ✅ FIX HERE

        user.setFname(userDetails.getFname());
        user.setLname(userDetails.getLname());
        user.setPhoneNo(userDetails.getPhoneNo());
        user.setAddress(userDetails.getAddress());
        user.setStatus(userDetails.getStatus());

        Users updatedUser = repository.save(user);

        return ResponseEntity.ok(updatedUser);
    }
}
