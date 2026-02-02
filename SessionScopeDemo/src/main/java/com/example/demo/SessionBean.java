package com.example.demo;

import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

@Component
@SessionScope
public class SessionBean {

	private final String sessonId;
	private String username;

	public SessionBean() {
		this.sessonId = UUID.randomUUID().toString();
		System.out.println("SessionBean Created " + sessonId);
	}
	
	public String getSessionId() {
		return sessonId;
	}
	

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}