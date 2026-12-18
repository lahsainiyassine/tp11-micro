package ma.rest.spring;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class MsBanqueApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldExposeComptesClientsProjectionsAndSearch() throws Exception {
        mockMvc.perform(get("/api/comptes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$._embedded.comptes.length()").value(3));

        mockMvc.perform(get("/api/comptes/1?projection=solde"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.solde").exists());

        mockMvc.perform(get("/api/comptes/1?projection=mobile"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.type").exists());

        mockMvc.perform(get("/api/clients/1/comptes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$._embedded.comptes.length()").value(2));

        mockMvc.perform(get("/api/comptes/search/byType?t=EPARGNE"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$._embedded.comptes.length()").value(2));
    }
}
