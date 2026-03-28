package com.learn.product.controller;

import com.learn.product.dto.UserDTO;
import com.learn.product.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping
    public UserDTO createUser(@RequestBody UserDTO dto){
        return userService.createUser(dto);

    }

}
