package sn.supdeco.academieapi.repository;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import sn.supdeco.academieapi.entity.Etudiant;

@DataJpaTest
@ActiveProfiles("test")
class EtudiantRepositoryTest {

    @Autowired
    private EtudiantRepository repository;

    @Test
    void persisteEtRetrouveUnEtudiantParEmail() {
        repository.save(new Etudiant("Awa", "Ndiaye", "awa@example.test"));

        assertThat(repository.findByEmail("awa@example.test"))
                .isPresent()
                .get()
                .extracting(Etudiant::getNom)
                .isEqualTo("Ndiaye");
        assertThat(repository.existsByEmail("awa@example.test")).isTrue();
    }
}
