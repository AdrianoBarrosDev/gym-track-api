package com.adev.gymtrack.controller;

import com.adev.gymtrack.dto.CreateUserDto;
import com.adev.gymtrack.dto.DeleteUserDto;
import com.adev.gymtrack.entity.User;
import com.adev.gymtrack.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody CreateUserDto createUserDto) {
        var userId = userService.createUser(createUserDto);
        if(userId != null) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.badRequest().build();
    }

    @PostMapping("/{userId}")
    public String buscarUsuarioPorId(@RequestBody String id) {
        return id;
    }

    @GetMapping("/all")
    public ResponseEntity<List<User>> listAllUsers() {
        var users = userService.listAllUsers();
        return ResponseEntity.ok(users);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<Void> deleteUser(@RequestBody DeleteUserDto deleteUserDto) {
        if(userService.deleteUser(deleteUserDto.userId())) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.internalServerError().build();
    }

}
