package com.SpringSecurity.SecurityPractice.controllers;

import com.SpringSecurity.SecurityPractice.dto.LoginDto;
import com.SpringSecurity.SecurityPractice.dto.LoginResponseDto;
import com.SpringSecurity.SecurityPractice.dto.SignUp;
import com.SpringSecurity.SecurityPractice.dto.UserDto;
import com.SpringSecurity.SecurityPractice.services.AuthService;
import com.SpringSecurity.SecurityPractice.services.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.web.bind.annotation.*;
import com.SpringSecurity.SecurityPractice.dto.LoginResponseDto;

import java.util.Arrays;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<UserDto> signUp(@RequestBody  SignUp signUp){
        UserDto userDto=userService.signUp(signUp);
        return ResponseEntity.ok(userDto);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginDto loginDto, HttpServletRequest request, HttpServletResponse response){
        LoginResponseDto loginResponseDto = authService.login(loginDto);
        Cookie cookie=new Cookie("refresh_token", loginResponseDto.getRefreshToken());

        cookie.setHttpOnly(true);
        response.addCookie(cookie);
        return ResponseEntity.ok(loginResponseDto);
    }

    @PostMapping("/refresh")
    public ResponseEntity<LoginResponseDto> refresh(HttpServletRequest request) {

        Cookie[] cookies = request.getCookies();
        if (cookies == null) {
            return ResponseEntity.status(401).build();
        }

        String refreshToken = Arrays.stream(cookies)
                .filter(cookie -> "refresh_token".equals(cookie.getName()))
                .findFirst()
                .map(Cookie::getValue)
                .orElse(null);

        if (refreshToken == null) {
            return ResponseEntity.status(401).build();
        }

        return ResponseEntity.ok(authService.refresh(refreshToken));
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(@CookieValue (name = "refresh_token",required = false)
                                             String refreshToken,HttpServletResponse response){

        authService.logout(refreshToken);
        Cookie cookie = new Cookie("refresh_token","");

        cookie.setHttpOnly(true);
        cookie.setPath("/auth");
        cookie.setMaxAge(0);

        response.addCookie(cookie);
        return ResponseEntity.ok("Logout Successfull");
    }

}
