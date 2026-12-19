package sn.supdeco.academieapi.repository;

import org.springframework.stereotype.Repository;
import sn.supdeco.academieapi.entity.Cours;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryCoursRepository implements CoursRepository {

    private final Map<Long, Cours> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    @Override
    public List<Cours> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Cours> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public boolean existsByCode(String code) {
        return store.values().stream()
                .anyMatch(cours -> cours.getCode().equals(code));
    }

    @Override
    public boolean existsByCodeAndIdNot(String code, Long id) {
        return store.values().stream()
                .anyMatch(cours ->
                        cours.getCode().equals(code) && !cours.getId().equals(id));
    }

    @Override
    public List<Cours> findByCredits(int credits) {
        return store.values().stream()
                .filter(cours -> cours.getCredits() == credits)
                .toList();
    }

    @Override
    public Cours save(Cours cours) {
        if (cours.getId() == null) {
            cours.setId(sequence.incrementAndGet());
        }
        store.put(cours.getId(), cours);
        return cours;
    }

    @Override
    public void deleteById(Long id) {
        store.remove(id);
    }
}
