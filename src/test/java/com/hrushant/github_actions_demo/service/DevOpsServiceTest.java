package com.hrushant.github_actions_demo.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DevOpsServiceTest {

    private DevOpsService devOpsService;

    @BeforeEach
    void setUp() {
        devOpsService = new DevOpsService();
    }

    @Test
    void shouldReturnHelloDevOpsEngineer() {

        String response = devOpsService.sayHello();

        assertEquals("Hello DevOps Engineer from Hrushant", response);
    }

    @Test
    void shouldReturnByeByeDevOpsEngineer() {

        String response = devOpsService.sayBye();

        assertEquals("Bye Bye DevOps Engineer", response);
    }
}