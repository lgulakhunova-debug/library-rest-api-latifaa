package com.example.library.controller;
import com.example.library.dto.AuthorResponse; import com.example.library.service.AuthorService; import org.junit.jupiter.api.Test; import org.springframework.beans.factory.annotation.Autowired; import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest; import org.springframework.boot.test.mock.mockito.MockBean; import org.springframework.http.MediaType; import org.springframework.test.web.servlet.MockMvc; import static org.mockito.Mockito.*; import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*; import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@WebMvcTest(AuthorController.class) class AuthorControllerTest {
 private final MockMvc mvc; @MockBean AuthorService service;
 @Autowired AuthorControllerTest(MockMvc mvc){this.mvc=mvc;}
 @Test void validCreateReturns201() throws Exception {when(service.create(any())).thenReturn(new AuthorResponse(1L,"Test Author",1980));mvc.perform(post("/api/authors").contentType(MediaType.APPLICATION_JSON).content("{\"fullName\":\"Test Author\",\"birthYear\":1980}" )).andExpect(status().isCreated()).andExpect(jsonPath("$.id").value(1));}
 @Test void blankNameReturns400() throws Exception {mvc.perform(post("/api/authors").contentType(MediaType.APPLICATION_JSON).content("{\"fullName\":\" ",\"birthYear\":1980}" )).andExpect(status().isBadRequest()).andExpect(jsonPath("$.status").value(400));}
}
