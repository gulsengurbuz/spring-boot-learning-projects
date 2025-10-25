package com.gulsengurbuz.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.gulsengurbuz.entity.user;
import com.gulsengurbuz.services.UserService;

@Configuration
public class AppConfig {
	@Bean
 public UserService userService() {
	 UserService userService = new UserService();
		List<user> userList = new ArrayList<>();
		userList.add(new user("gulsen"));
		userList.add(new user("gurbuz"));
		
		userService.setUserList(userList);
		return userService;
}
}
