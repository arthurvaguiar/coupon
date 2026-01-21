package com.example.coupon.resource;

import com.example.coupon.repository.CouponRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
@Transactional
class CouponResourceIT {

    @Autowired
    MockMvc mockMvc;
    @Autowired
    CouponRepository couponRepository;

    @Autowired
    ObjectMapper objectMapper;

    @Test
    void testCreateCouponSuccessfully() throws Exception {
        var request = Map.of("code", "A@B#C-123", "description", "Promocao", "discountValue", 1.5, "expirationDate", "2030-01-01T00:00:00", "published", true);
        String json = objectMapper.writeValueAsString(request);
        mockMvc.perform(post("/api/coupons").contentType(MediaType.APPLICATION_JSON)
                        .content(json)).andExpect(status().isCreated())
                .andExpect(jsonPath("$.code").value("ABC123"))
                .andExpect(jsonPath("$.status").value("ACTIVE"));
        var saved = couponRepository.findByCode("ABC123");
        assertTrue(saved.isPresent());
        assertEquals("Promocao", saved.get().getDescription());
    }
}