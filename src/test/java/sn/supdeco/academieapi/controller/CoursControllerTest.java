package sn.supdeco.academieapi.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;
import sn.supdeco.academieapi.dto.CoursRequest;
import sn.supdeco.academieapi.dto.CoursResponse;
import sn.supdeco.academieapi.exception.ConflictException;
import sn.supdeco.academieapi.exception.GlobalExceptionHandler;
import sn.supdeco.academieapi.exception.ResourceNotFoundException;
import sn.supdeco.academieapi.service.CoursService;

@WebMvcTest(CoursController.class)
@AutoConfigureMockMvc(addFilters = false)
@Import(GlobalExceptionHandler.class)
class CoursControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CoursService service;

    @Test
    void listeLesCours() throws Exception {
        when(service.lister(null)).thenReturn(List.of(
                new CoursResponse(1L, "JAVA", "Java", 6)));

        mockMvc.perform(get("/api/cours"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].code").value("JAVA"));
    }

    @Test
    void creeUnCoursAvecLocation() throws Exception {
        when(service.creer(any(CoursRequest.class)))
                .thenReturn(new CoursResponse(1L, "JAVA", "Java", 6));

        mockMvc.perform(post("/api/cours")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"code":"JAVA","intitule":"Java","credits":6}
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "http://localhost/api/cours/1"))
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void signaleUnCoursIntrouvable() throws Exception {
        when(service.trouver(99L)).thenThrow(new ResourceNotFoundException("Cours", 99L));

        mockMvc.perform(get("/api/cours/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title").value("Ressource introuvable"));
    }

    @Test
    void refuseUnCodeDejaUtilise() throws Exception {
        when(service.creer(any(CoursRequest.class)))
                .thenThrow(new ConflictException("Le code de cours existe déjà : JAVA"));

        mockMvc.perform(post("/api/cours")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"code":"JAVA","intitule":"Java","credits":6}
                                """))
                .andExpect(status().isConflict());
    }

    @Test
    void valideLeCorpsDeLaRequete() throws Exception {
        mockMvc.perform(post("/api/cours")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"code":"","intitule":"","credits":0}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.erreurs.code").exists());
    }
}
