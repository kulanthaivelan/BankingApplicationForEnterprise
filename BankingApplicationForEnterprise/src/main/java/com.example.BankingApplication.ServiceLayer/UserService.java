package com.example.BankingApplication.ServiceLayer;

import com.example.BankingApplication.DTO.LoginRequest;
import com.example.BankingApplication.DTO.RegisterRequest;
import com.example.BankingApplication.Entity.User;

public interface UserService {

User registerUser(RegisterRequest request);
String loginUser(LoginRequest request);

}
