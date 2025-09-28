package org.example.jwt.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.jwt.dto.sign.SignUpReq;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc // MockMvc 자동 설정
class AuthControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void signUp() throws Exception{
        // given
        SignUpReq signUpReq = new SignUpReq("UserName_1", "010xxxxxxxx",
                "UserId_1", "UserPassword_1");

        // when
        MockHttpServletRequestBuilder mockHttpReqBuilder = post("/v1/auth/sign/up")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .accept(MediaType.APPLICATION_JSON_VALUE)
                .content(objectMapper.writeValueAsString(signUpReq));

        mockMvc.perform(mockHttpReqBuilder)
                .andExpect(status().isOk())
                .andDo(print());

        // then
    }

    @Test
    void signIn() throws Exception{
        // given

        // when

        // then
    }
}