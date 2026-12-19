package sn.supdeco.academieapi.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import sn.supdeco.academieapi.dto.CoursRequest;
import sn.supdeco.academieapi.dto.CoursResponse;
import sn.supdeco.academieapi.entity.Cours;
import sn.supdeco.academieapi.exception.ConflictException;
import sn.supdeco.academieapi.exception.ResourceNotFoundException;
import sn.supdeco.academieapi.repository.CoursRepository;

@ExtendWith(MockitoExtension.class)
class CoursServiceTest {

    @Mock
    private CoursRepository repository;

    private CoursService service;

    @BeforeEach
    void setUp() {
        service = new CoursService(repository);
    }

    @Test
    void listeEtFiltreLesCoursParCredits() {
        Cours cours = new Cours(1L, "JAVA", "Java", 6);
        when(repository.findAll()).thenReturn(List.of(cours));
        when(repository.findByCredits(6)).thenReturn(List.of(cours));

        assertEquals(List.of(CoursResponse.from(cours)), service.lister());
        assertEquals(List.of(CoursResponse.from(cours)), service.lister(6));
    }

    @Test
    void listeTousLesCoursQuandLeFiltreEstAbsent() {
        Cours cours = new Cours(1L, "JAVA", "Java", 6);
        when(repository.findAll()).thenReturn(List.of(cours));

        assertEquals(List.of(CoursResponse.from(cours)), service.lister(null));
    }

    @Test
    void creeUnCoursEtRefuseUnCodeDejaUtilise() {
        CoursRequest request = new CoursRequest("JAVA", "Java", 6);
        when(repository.existsByCode("JAVA")).thenReturn(false, true);
        when(repository.save(org.mockito.ArgumentMatchers.any(Cours.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        assertEquals("JAVA", service.creer(request).code());
        assertThrows(ConflictException.class, () -> service.creer(request));
    }

    @Test
    void trouveEtModifieUnCours() {
        Cours cours = new Cours(1L, "JAVA", "Java", 6);
        when(repository.findById(1L)).thenReturn(Optional.of(cours));
        when(repository.existsByCodeAndIdNot("SPRING", 1L)).thenReturn(false);
        when(repository.save(cours)).thenReturn(cours);

        CoursResponse response = service.modifier(1L, new CoursRequest("SPRING", "Spring", 8));

        assertEquals("SPRING", response.code());
        assertEquals(response, service.trouver(1L));
    }

    @Test
    void refuseLaModificationAvecUnCodeDejaUtilise() {
        when(repository.findById(1L))
                .thenReturn(Optional.of(new Cours(1L, "JAVA", "Java", 6)));
        when(repository.existsByCodeAndIdNot("SPRING", 1L)).thenReturn(true);

        assertThrows(ConflictException.class,
                () -> service.modifier(1L, new CoursRequest("SPRING", "Spring", 8)));
    }

    @Test
    void supprimeUnCoursExistantEtSignaleUnCoursManquant() {
        when(repository.findById(1L))
                .thenReturn(Optional.of(new Cours(1L, "JAVA", "Java", 6)));
        when(repository.findById(2L)).thenReturn(Optional.empty());

        service.supprimer(1L);
        verify(repository).deleteById(1L);
        assertThrows(ResourceNotFoundException.class, () -> service.supprimer(2L));
    }

    @Test
    void signaleUnCoursIntrouvableLorsDeLaRecherche() {
        when(repository.findById(4L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.trouver(4L));
    }
}
