package com.fileshare.controller;

import com.fileshare.dto.CreateUserDTO;
import com.fileshare.dto.UserViewDTO;
import com.fileshare.entity.User;
import com.fileshare.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<UserViewDTO> createUser(@Valid @RequestBody CreateUserDTO userDTO) {
        User newUser = userService.createUser(userDTO);
        return new ResponseEntity<>(toViewDTO(newUser), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserViewDTO> getUserById(@PathVariable Integer id) {
        User user = userService.getUserById(id);
        return ResponseEntity.ok(toViewDTO(user));
    }

    private UserViewDTO toViewDTO(User user) {
        UserViewDTO dto = new UserViewDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        return dto;
    }
}