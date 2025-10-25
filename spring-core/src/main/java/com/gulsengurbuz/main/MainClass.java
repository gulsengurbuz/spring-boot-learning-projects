package com.gulsengurbuz.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.gulsengurbuz.LoginService;
import com.gulsengurbuz.config.AppConfig;
import com.gulsengurbuz.entity.user;
import com.gulsengurbuz.services.UserService;

public class MainClass {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext context= new AnnotationConfigApplicationContext(AppConfig.class);
		UserService userService =context.getBean(UserService.class);
		
		for (user  User : userService.getUserList()) {
			System.out.println(User);
		}
		
		
		LoginService loginService =new LoginService();
		loginService.Login();
		
		
		
	}

}
