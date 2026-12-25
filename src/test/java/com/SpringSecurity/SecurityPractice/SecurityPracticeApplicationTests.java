package com.SpringSecurity.SecurityPractice;

import com.SpringSecurity.SecurityPractice.entities.User;
import com.SpringSecurity.SecurityPractice.services.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SecurityPracticeApplicationTests {

	@Autowired
	private JwtService jwtService;

	@Test
	void contextLoads() {

//		User user=new User(4L,"chacha@gmail.com","1234","Choco");

//		String token= jwtService.generateToken(user);
//		System.out.println(token);
//		Long id =jwtService.getUserIdFromToken(token);
//		System.out.println(id);

	}

}
