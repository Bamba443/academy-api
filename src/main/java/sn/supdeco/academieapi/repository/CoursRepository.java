package sn.supdeco.academieapi.repository;

import sn.supdeco.academieapi.entity.Cours;

import java.util.List;
import java.util.Optional;

public interface CoursRepository {
    List<Cours> findAll();

    Optional<Cours> findById(Long id);

    boolean existsByCode(String code);

    boolean existsByCodeAndIdNot(String code, Long id);

    List<Cours> findByCredits(int credits);

    Cours save(Cours cours);

    void deleteById(Long id);
}
