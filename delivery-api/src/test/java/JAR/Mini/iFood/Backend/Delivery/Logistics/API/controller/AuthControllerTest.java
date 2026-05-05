package JAR.Mini.iFood.Backend.Delivery.Logistics.API.controller;

import JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.request.LoginRequest;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.request.RegisterRequest;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.model.RoleName;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("dev")
class AuthControllerTest {

    @Autowired private MockMvc       mockMvc;
    @Autowired private ObjectMapper  objectMapper;

    @Test
    void deveRegistrarUsuarioComSucesso() throws Exception {
        RegisterRequest req = new RegisterRequest();
        req.setNome("Maria Teste");
        req.setEmail("maria.teste@email.com");
        req.setSenha("senha123");
        req.setRole(RoleName.CLIENTE);

        mockMvc.perform(post("/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.token").isNotEmpty())
                .andExpect(jsonPath("$.tipo").value("Bearer"));
    }

    @Test
    void deveRetornar400ComEmailInvalido() throws Exception {
        RegisterRequest req = new RegisterRequest();
        req.setNome("Teste");
        req.setEmail("nao-e-email");
        req.setSenha("senha123");
        req.setRole(RoleName.CLIENTE);

        mockMvc.perform(post("/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    void deveRetornar400ComSenhaCurta() throws Exception {
        RegisterRequest req = new RegisterRequest();
        req.setNome("Teste");
        req.setEmail("teste2@email.com");
        req.setSenha("123");
        req.setRole(RoleName.CLIENTE);

        mockMvc.perform(post("/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void deveRetornar401ComCredenciaisErradas() throws Exception {
        LoginRequest req = new LoginRequest();
        req.setEmail("naoexiste@email.com");
        req.setSenha("senhaerrada");

        mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isUnauthorized());
    }
}