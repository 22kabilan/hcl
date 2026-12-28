package com.example.app.config;

import com.example.app.controller.CustomerController;
import com.example.app.controller.ServiceCatalogController;
import com.example.app.service.CustomerService;
import com.example.app.service.ServiceCatalogService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest({ServiceCatalogController.class, CustomerController.class})
@Import(SecurityConfig.class)
class SecurityConfigTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ServiceCatalogService serviceCatalogService;

    @MockitoBean
    private CustomerService customerService;

    @Test
    void getServices_isPublic_returnsOk() throws Exception {
        when(serviceCatalogService.getAllServices()).thenReturn(List.of());

        mockMvc.perform(get("/api/services"))
            .andExpect(status().isOk());
    }

    @Test
    void getCustomers_withoutAuth_returnsUnauthorized() throws Exception {
        mockMvc.perform(get("/api/customers"))
            .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(roles = "USER")
    void getCustomers_withUserRole_returnsOk() throws Exception {
        when(customerService.getAllCustomers()).thenReturn(List.of());

        mockMvc.perform(get("/api/customers"))
            .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "USER")
    void createService_withUserRole_returnsForbidden() throws Exception {
        mockMvc.perform(post("/api/services")
                .contentType("application/json")
                .content("{\"name\":\"Wash\",\"price\":10.0}"))
            .andExpect(status().isForbidden());
    }
}
