package sn.supdeco.academieapi.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.supdeco.academieapi.entity.Etudiant;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    Optional<Etudiant> findByEmail(String email);

    boolean existsByEmail(String email);
}
