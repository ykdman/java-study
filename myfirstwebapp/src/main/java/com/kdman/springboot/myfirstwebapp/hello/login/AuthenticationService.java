package com.kdman.springboot.myfirstwebapp.hello.login;

import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {
    public boolean authenticate(String username, String password) {
        boolean isValidUserName = username.equalsIgnoreCase("kdman");
        boolean isValidPassword = password.equalsIgnoreCase("dummy");
        return isValidPassword && isValidUserName;
    }
}
