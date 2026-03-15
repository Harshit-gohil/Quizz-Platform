package com.Quizz.Quizz.Controller;

import com.Quizz.Quizz.DTO.CreateUserDTO;
import com.Quizz.Quizz.DTO.CreateUserDTO;
import com.Quizz.Quizz.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/create")
    public Long createUser(@RequestBody CreateUserDTO request) {
        return userService.createUser(request.getUsername());
    }
}
