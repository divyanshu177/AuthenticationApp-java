package com.divyansh.marketplace.controller;

import com.divyansh.marketplace.model.User;
import com.divyansh.marketplace.service.UserService;
import com.divyansh.marketplace.util.JwtUtil;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService){
    this.userService = userService;
    }

    @PostMapping("/register")
    public User Register(@RequestBody User user){
        return userService.registerUser(user);
    }
    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpServletResponse response) {

        userService.loginUser(email, password);

        // 🔥 generate JWT
        String token = JwtUtil.generateToken(email);

        
        Cookie cookie = new Cookie("token", token);
        cookie.setHttpOnly(true); // secure
        cookie.setPath("/");
        cookie.setMaxAge(60 * 60); // 1 hour

        response.addCookie(cookie);

        return "Login successful";
    }
    @GetMapping
    public List<User> GetAllUsers(){
        return userService.getAllUsers();
    }

}
