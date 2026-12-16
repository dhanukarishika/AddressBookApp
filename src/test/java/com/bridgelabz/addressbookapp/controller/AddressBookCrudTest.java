package com.bridgelabz.addressbookapp.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class AddressBookCrudTest {

    @Autowired MockMvc mvc;
    @Autowired ObjectMapper mapper;

    @Test
    void completeCrudLifecycle() throws Exception {

        String base = "/addressbookservice";

        String result = mvc.perform(post(base + "/create")
                .contentType("application/json")
                .content("""
                    {"name":"Rishika","city":"Ranchi","phone":"9876543210"}
                    """))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        int id = mapper.readTree(result).path("data").path("id").asInt();

        mvc.perform(get(base + "/get/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value("Rishika"));

        mvc.perform(put(base + "/update/" + id)
                .contentType("application/json")
                .content("""
                    {"name":"Rishika","city":"Bangalore","phone":"9876543210"}
                    """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.city").value("Bangalore"));

        mvc.perform(delete(base + "/delete/" + id))
                .andExpect(status().isOk());

        mvc.perform(get(base + "/get/" + id))
                .andExpect(status().isNotFound());

        mvc.perform(delete(base + "/delete/" + id))
                .andExpect(status().isNotFound());
    }

    @Test
    void invalidPhoneReturns400() throws Exception {
        mvc.perform(post("/addressbookservice/create")
                .contentType("application/json")
                .content("""
                    {"name":"Rishika","city":"Ranchi","phone":"123"}
                    """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.data.phone").exists());
    }
}
