package com.SpringSecurity.SecurityPractice.dto;

import com.SpringSecurity.SecurityPractice.entities.enums.Permission;
import com.SpringSecurity.SecurityPractice.entities.enums.Role;
import lombok.Data;

import java.util.Set;

@Data
public class SignUp {

   private String email;
   private String password;
   private String name;
   private Set<Role> roles;
   private Set<Permission> permissions;
}
