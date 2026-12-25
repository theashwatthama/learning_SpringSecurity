package com.SpringSecurity.SecurityPractice.services;

import com.SpringSecurity.SecurityPractice.dto.LoginDto;
import com.SpringSecurity.SecurityPractice.dto.SignUp;
import com.SpringSecurity.SecurityPractice.dto.UserDto;
import com.SpringSecurity.SecurityPractice.entities.User;
import com.SpringSecurity.SecurityPractice.exceptions.ResourceNotFoundException;
import com.SpringSecurity.SecurityPractice.repositories.UserRepo;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepo userRepo;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepo.findByEmail(username).orElseThrow(()-> new BadCredentialsException("User with  this  email not found"));
    }

    public User getUserById(Long userId){
        return userRepo.findById(userId).orElseThrow(()->new ResourceNotFoundException("User with id Not Found "+userId));
    }

    public User getUserByEmail(String email){
        return userRepo.findByEmail(email).orElse(null);
    }

    public User save(User newUser){
        return userRepo.save(newUser);
    }

    public UserDto signUp(SignUp signUp) {
        Optional<User> user=userRepo.findByEmail(signUp.getEmail());
        if(user.isPresent()){
            throw new RuntimeException("User with this Email Already exists "+signUp.getEmail());
        }
        User toBeCreated = modelMapper.map(signUp,User.class);
        toBeCreated.setPassword(passwordEncoder.encode(toBeCreated.getPassword()));
        User savedUser = userRepo.save(toBeCreated);
        return modelMapper.map(savedUser,UserDto.class);


    }
}














