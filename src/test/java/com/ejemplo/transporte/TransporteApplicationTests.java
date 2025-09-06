package com.ejemplo.transporte;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TransporteApplicationTests {

    @Autowired
    private MockMvc mvc;

    @Test
    void detalleDebeResponder200() throws Exception {
        mvc.perform(get("/api/usos/detalle")
                .param("ini", "2025-02-01T00:00:00Z")
                .param("fin", "2025-02-28T23:59:59Z"))
                .andExpect(status().isOk());
    }
}
