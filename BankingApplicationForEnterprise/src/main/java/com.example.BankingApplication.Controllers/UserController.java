package com.example.BankingApplication.Controllers;


import com.example.BankingApplication.DTO.LoginRequest;
import com.example.BankingApplication.DTO.RegisterRequest;
import com.example.BankingApplication.Entity.User;
import com.example.BankingApplication.ServiceLayer.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class UserController {
@Autowired
private UserService userService;

@PostMapping("/register")
public User registerUser(@RequestBody RegisterRequest request){
    return userService.registerUser(request);
}

@PostMapping("/login")
public String loginUser(@RequestBody LoginRequest request)
{
    return userService.loginUser(request);
}

}
