package com.http.api.hello_api.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class HelloControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("GET /hello-world?name=alice should return 200 with success message")
    void testValidNameAlice() throws Exception {
        mockMvc.perform(get("/hello-world").param("name", "alice"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.message").value("Hello Alice"))
            .andExpect(jsonPath("$.error").doesNotExist());
    }

    @Test
    @DisplayName("GET /hello-world?name=bob should return 200 with success message")
    void testValidNameBob() throws Exception {
        mockMvc.perform(get("/hello-world").param("name", "bob"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.message").value("Hello Bob"))
            .andExpect(jsonPath("$.error").doesNotExist());
    }

    @Test
    @DisplayName("GET /hello-world?name=Mary should return 200 with success message")
    void testValidNameMary() throws Exception {
        mockMvc.perform(get("/hello-world").param("name", "Mary"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.message").value("Hello Mary"))
            .andExpect(jsonPath("$.error").doesNotExist());
    }

    @Test
    @DisplayName("GET /hello-world?name=ALICE should return 200 with success message")
    void testValidNameUppercase() throws Exception {
        mockMvc.perform(get("/hello-world").param("name", "ALICE"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.message").value("Hello Alice"))
            .andExpect(jsonPath("$.error").doesNotExist());
    }

    @Test
    @DisplayName("GET /hello-world?name=a should return 200 with success message")
    void testValidSingleCharacterA() throws Exception {
        mockMvc.perform(get("/hello-world").param("name", "a"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.message").value("Hello A"))
            .andExpect(jsonPath("$.error").doesNotExist());
    }

    @Test
    @DisplayName("GET /hello-world?name=m should return 200 with success message")
    void testValidSingleCharacterM() throws Exception {
        mockMvc.perform(get("/hello-world").param("name", "m"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.message").value("Hello M"))
            .andExpect(jsonPath("$.error").doesNotExist());
    }

    @Test
    @DisplayName("GET /hello-world?name=nancy should return 400 with error message")
    void testInvalidNameNancy() throws Exception {
        mockMvc.perform(get("/hello-world").param("name", "nancy"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value("Invalid Input"))
            .andExpect(jsonPath("$.message").doesNotExist());
    }

    @Test
    @DisplayName("GET /hello-world?name=olivia should return 400 with error message")
    void testInvalidNameOlivia() throws Exception {
        mockMvc.perform(get("/hello-world").param("name", "olivia"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value("Invalid Input"))
            .andExpect(jsonPath("$.message").doesNotExist());
    }

    @Test
    @DisplayName("GET /hello-world?name=zoe should return 400 with error message")
    void testInvalidNameZoe() throws Exception {
        mockMvc.perform(get("/hello-world").param("name", "zoe"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value("Invalid Input"))
            .andExpect(jsonPath("$.message").doesNotExist());
    }

    @Test
    @DisplayName("GET /hello-world?name=n should return 400 with error message")
    void testInvalidSingleCharacterN() throws Exception {
        mockMvc.perform(get("/hello-world").param("name", "n"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value("Invalid Input"))
            .andExpect(jsonPath("$.message").doesNotExist());
    }

    @Test
    @DisplayName("GET /hello-world without name parameter should return 400 with error message")
    void testMissingNameParameter() throws Exception {
        mockMvc.perform(get("/hello-world"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value("Invalid Input"))
            .andExpect(jsonPath("$.message").doesNotExist());
    }

    @Test
    @DisplayName("GET /hello-world?name= (empty) should return 400 with error message")
    void testEmptyNameParameter() throws Exception {
        mockMvc.perform(get("/hello-world").param("name", ""))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value("Invalid Input"))
            .andExpect(jsonPath("$.message").doesNotExist());
    }

    @Test
    @DisplayName("GET /hello-world?name=   (whitespace) should return 400 with error message")
    void testWhitespaceNameParameter() throws Exception {
        mockMvc.perform(get("/hello-world").param("name", "   "))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value("Invalid Input"))
            .andExpect(jsonPath("$.message").doesNotExist());
    }

    @Test
    @DisplayName("GET /hello-world?name=  alice  (with spaces) should trim and return 200")
    void testNameWithSpaces() throws Exception {
        mockMvc.perform(get("/hello-world").param("name", "  alice  "))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.message").value("Hello Alice"))
            .andExpect(jsonPath("$.error").doesNotExist());
    }

    @Test
    @DisplayName("GET /hello-world?name=123alice should return 400 with error message")
    void testNameStartingWithNumber() throws Exception {
        mockMvc.perform(get("/hello-world").param("name", "123alice"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value("Invalid Input"))
            .andExpect(jsonPath("$.message").doesNotExist());
    }

    @Test
    @DisplayName("GET /hello-world?name=@alice should return 400 with error message")
    void testNameStartingWithSpecialCharacter() throws Exception {
        mockMvc.perform(get("/hello-world").param("name", "@alice"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value("Invalid Input"))
            .andExpect(jsonPath("$.message").doesNotExist());
    }
}
