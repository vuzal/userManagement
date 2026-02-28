package com.vusal.usermanagement.service;

import com.vusal.usermanagement.dto.UserCreateDto;
import com.vusal.usermanagement.dto.UserLoginDto;
import com.vusal.usermanagement.entity.User;
import com.vusal.usermanagement.exception.*;
import com.vusal.usermanagement.repository.UserRepository;
import jakarta.validation.ValidationException;
import lombok.AllArgsConstructor;
import lombok.Data;

import org.springframework.stereotype.Service;

@Data
@AllArgsConstructor
@Service
public class UserService {
   private final UserRepository userRepository;

    public void createUser(UserCreateDto userCreateDto) {
        if (userRepository.existsByUsername(userCreateDto.getUsername())) {
            throw new  UserNameAlreadyTakenException("Username is already taken");
        }
        if (userRepository.existsByEmail(userCreateDto.getEmail())) {
            throw new  EmailAlreadyUsedException("Email is already used");
        }
        if (userCreateDto.getUsername().length()<3||userCreateDto.getUsername().length()>20){
            throw new ValidationException("Username length should be between 3 and 20 characters");
        }
        if (userCreateDto.getPassword().length()<6){
            throw new ValidationException("Password must be at least 6 characters");
        }

        User user=new User();
        user.setUsername(userCreateDto.getUsername());
        user.setEmail(userCreateDto.getEmail());
        user.setPassword(userCreateDto.getPassword());
        userRepository.save(user);
    }

    public void login(UserLoginDto userLoginDto) {
        User user=userRepository.findByUsername(userLoginDto.getUsername()).orElseThrow(()->new UserNotFoundException("User must be exist"));
        if (user.getLocked()){
            throw new UserLockedException("User is locked");
        }
        if (!user.getPassword().equals(userLoginDto.getPassword())){
            user.setLoginAttempts(user.getLoginAttempts()+1);
            if (user.getLoginAttempts()>=3){
                user.setLocked(true);
            }
            throw new ValidationException("Wrong password");
        }
        user.setLoginAttempts(0);
    }

    public void unlockUser(Long id){
        User user=userRepository.findById(id).orElseThrow(()->new UserNotFoundException("User must be exist"));
        if (!user.getLocked()){
            throw new InvalidOperationException("User is already unlocked");
        }
        user.setLocked(false);
        user.setLoginAttempts(0);
    }
}
