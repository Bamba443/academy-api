package sn.supdeco.academieapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.supdeco.academieapi.entity.Inscription;

public interface InscriptionRepository extends JpaRepository<Inscription, Long> {
    boolean existsByEtudiantIdAndCoursId(Long etudiantId, Long coursId);
}
