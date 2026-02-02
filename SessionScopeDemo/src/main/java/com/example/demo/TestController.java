package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

	private final SessionBean sessionBean;
	
	public TestController(SessionBean sessionBean)
	{
		this.sessionBean=sessionBean;
	}
	@GetMapping("/register")
	public String setName() {
	    sessionBean.setUsername("ajay");

	    return "Registered user: "
	         + sessionBean.getUsername()
	         + " | Session ID: "
	         + sessionBean.getSessionId();
	}
	
	@GetMapping("/login")
	public String getName() {
	    return "Logged user: "
	         + sessionBean.getUsername()
	         + " | Session ID: "
	         + sessionBean.getSessionId();
	}

}