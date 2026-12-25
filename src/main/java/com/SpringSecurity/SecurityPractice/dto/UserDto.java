package com.SpringSecurity.SecurityPractice.dto;

import com.SpringSecurity.SecurityPractice.entities.enums.Role;
import lombok.Data;

import java.util.Set;

@Data
public class UserDto {
    private Long id;
    private String email;
    private String name;
}
