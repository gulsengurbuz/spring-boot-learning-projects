package com.gulsengurbuz;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.gulsengurbuz.config.AppConfig;
import com.gulsengurbuz.services.UserService;

public class LoginService {

   public void Login() {
	
	   AnnotationConfigApplicationContext context= new AnnotationConfigApplicationContext(AppConfig.class);
		UserService userService =context.getBean(UserService.class);
		
}
	
	
}
