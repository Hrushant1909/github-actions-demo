package com.hrushant.github_actions_demo.controller;

import com.hrushant.github_actions_demo.service.DevOpsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/devops")
public class DevOpsController {

    private final DevOpsService devOpsService;

    public DevOpsController(DevOpsService devOpsService) {
        this.devOpsService = devOpsService;
    }

    @GetMapping("/hello")
    public String helloDevOpsEngineer() {
        return devOpsService.sayHello();
    }

    @GetMapping("/bye")
    public String byeDevOpsEngineer() {
        return devOpsService.sayBye();
    }
}