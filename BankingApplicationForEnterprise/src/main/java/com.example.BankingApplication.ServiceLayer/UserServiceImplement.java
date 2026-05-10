package com.example.BankingApplication.ServiceLayer;

import com.example.BankingApplication.DTO.LoginRequest;
import com.example.BankingApplication.DTO.RegisterRequest;
import com.example.BankingApplication.Entity.User;
import com.example.BankingApplication.Repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImplement implements UserService{
    @Autowired
    private UserRepository userRepo;
    @Autowired
    private AuditService auditService;


    @Override
    public User registerUser(RegisterRequest request) {

        User user=new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setPassword(request.getPassword());
        user.setRole("USER");
        if(request.getUserType()!=null){
            user.setUserType(request.getUserType());
        }
        else{
            user.setUserType("REGULAR");
        }
        auditService.log("REGISTER_USER",user.getEmail(),"USER",user.getId(),null,user.toString(),"SUCCESS");
        return userRepo.save(user);
    }

    @Override
    public String loginUser(LoginRequest request) {
        Optional<User> userOptional=userRepo.findByEmail(request.getEmail());
        if(!userOptional.isPresent()){
            return "User not found";
        }
        User user=userOptional.get();
        if(user.getPassword().equals(request.getPassword())){
            auditService.log("LOGIN",user.getEmail(),"USER",user.getId(),null,"User Logged in","SUCCESS");
            return "Login Successfully";
        }
        else{
            return "Invalid Password";
        }

    }
}
