package sn.supdeco.academieapi.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import sn.supdeco.academieapi.entity.Cours;
import sn.supdeco.academieapi.entity.Etudiant;
import sn.supdeco.academieapi.entity.Inscription;
import sn.supdeco.academieapi.exception.ConflictException;
import sn.supdeco.academieapi.exception.ResourceNotFoundException;
import sn.supdeco.academieapi.repository.CoursRepository;
import sn.supdeco.academieapi.repository.EtudiantRepository;
import sn.supdeco.academieapi.repository.InscriptionRepository;

@ExtendWith(MockitoExtension.class)
class InscriptionServiceTest {

    @Mock
    private EtudiantRepository etudiantRepository;
    @Mock
    private InscriptionRepository inscriptionRepository;
    @Mock
    private CoursRepository coursRepository;

    private InscriptionService service;
    private Etudiant etudiant;

    @BeforeEach
    void setUp() {
        service = new InscriptionService(
                etudiantRepository, inscriptionRepository, coursRepository);
        etudiant = new Etudiant("Awa", "Ndiaye", "awa@example.test");
    }

    @Test
    void inscritUnEtudiantAuCours() {
        when(etudiantRepository.findById(7L)).thenReturn(Optional.of(etudiant));
        when(coursRepository.findById(2L))
                .thenReturn(Optional.of(new Cours(2L, "JAVA", "Java", 6)));
        when(inscriptionRepository.existsByEtudiantIdAndCoursId(7L, 2L)).thenReturn(false);
        when(inscriptionRepository.save(any(Inscription.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Inscription resultat = service.inscrire(7L, 2L);

        assertEquals(etudiant, resultat.getEtudiant());
        assertEquals(2L, resultat.getCoursId());
        verify(inscriptionRepository).save(any(Inscription.class));
    }

    @Test
    void refuseUneDoubleInscription() {
        when(etudiantRepository.findById(7L)).thenReturn(Optional.of(etudiant));
        when(coursRepository.findById(2L))
                .thenReturn(Optional.of(new Cours(2L, "JAVA", "Java", 6)));
        when(inscriptionRepository.existsByEtudiantIdAndCoursId(7L, 2L)).thenReturn(true);

        assertThrows(ConflictException.class, () -> service.inscrire(7L, 2L));
    }

    @Test
    void signaleUnEtudiantIntrouvable() {
        when(etudiantRepository.findById(7L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.inscrire(7L, 2L));
        verifyNoInteractions(inscriptionRepository, coursRepository);
    }

    @Test
    void signaleUnCoursIntrouvable() {
        when(etudiantRepository.findById(7L)).thenReturn(Optional.of(etudiant));
        when(coursRepository.findById(2L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.inscrire(7L, 2L));
    }
}
