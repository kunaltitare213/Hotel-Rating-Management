package com.lcwd.user.service.Controller;

import com.lcwd.user.service.entities.User;
import com.lcwd.user.service.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;


    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user){// @RequestBody use karne se Json se user object me deserilized karega
      User user1 = userService.saveUser(user);
      return ResponseEntity.status(HttpStatus.CREATED).body(user1);
    }


    @GetMapping
    public ResponseEntity<List<User>> getAllUser(){
      List<User> users = userService.getAllUser();
      return ResponseEntity.ok(users);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<User> getUserById(@PathVariable  String userId){
        User user = userService.getUser(userId);
        return ResponseEntity.ok(user);
    }

    @PutMapping("/{userId")
    public ResponseEntity<User> updateUserById(@PathVariable String userId, @RequestBody User user) {
       User updatedUser = userService.updateUser(userId,user);
       return ResponseEntity.status(HttpStatus.CREATED).body(updatedUser);

    }

    @DeleteMapping("/{userId")
    public String deleteUserById(@PathVariable String userId){
        userService.deleteUserById(userId);
        return "Deleted Successfully";
    }
}
