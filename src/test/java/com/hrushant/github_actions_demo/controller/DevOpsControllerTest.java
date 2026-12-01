package com.hrushant.github_actions_demo.controller;



import com.hrushant.github_actions_demo.service.DevOpsService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DevOpsController.class)
class DevOpsControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DevOpsService devOpsService;

    @Test
    void shouldReturnHelloDevOpsEngineer() throws Exception {

        when(devOpsService.sayHello())
                .thenReturn("Hello DevOps Engineer");

        mockMvc.perform(get("/api/devops/hello"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello DevOps Engineer"));
    }

    @Test
    void shouldReturnByeByeDevOpsEngineer() throws Exception {

        when(devOpsService.sayBye())
                .thenReturn("Bye Bye DevOps Engineer");

        mockMvc.perform(get("/api/devops/bye"))
                .andExpect(status().isOk())
                .andExpect(content().string("Bye Bye DevOps Engineer"));
    }
}
