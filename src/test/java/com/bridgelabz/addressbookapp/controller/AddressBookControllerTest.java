package com.bridgelabz.addressbookapp.controller;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest
@AutoConfigureMockMvc
class AddressBookControllerTest {
    @Autowired MockMvc mvc;
    @Test void getAndPostWork() throws Exception {
        mvc.perform(get("/addressbookservice/")).andExpect(status().isOk());
        mvc.perform(post("/addressbookservice/create").contentType(MediaType.APPLICATION_JSON)
            .content("{\"name\":\"Lisa\",\"city\":\"Mumbai\",\"phone\":\"9876543210\"}"))
            .andExpect(status().isCreated()).andExpect(jsonPath("$.data.name").value("Lisa"));
    }
    @Test void invalidPayloadReturns400() throws Exception {
        mvc.perform(post("/addressbookservice/create").contentType(MediaType.APPLICATION_JSON)
            .content("{}"))
            .andExpect(status().isBadRequest());
    }
    @Test void unknownIdReturns404() throws Exception {
        mvc.perform(get("/addressbookservice/get/99999")).andExpect(status().isNotFound());
    }
}
