package com.hrushant.github_actions_demo.service;


import org.springframework.stereotype.Service;

@Service
public class DevOpsService {

    public String sayHello() {
        return "Hello DevOps Engineer";
    }

    public String sayBye() {
        return "Bye Bye DevOps Engineer";
    }
}