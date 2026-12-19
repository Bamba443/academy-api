package sn.supdeco.academieapi.service;

import org.springframework.stereotype.Service;
import sn.supdeco.academieapi.dto.CoursRequest;
import sn.supdeco.academieapi.dto.CoursResponse;
import sn.supdeco.academieapi.entity.Cours;
import sn.supdeco.academieapi.exception.ConflictException;
import sn.supdeco.academieapi.exception.ResourceNotFoundException;
import sn.supdeco.academieapi.repository.CoursRepository;

import java.util.List;

@Service
public class CoursService {

    private final CoursRepository repository;

    public CoursService(CoursRepository repository) {
        this.repository = repository;
    }

    public List<CoursResponse> lister() {
        return repository.findAll().stream().map(CoursResponse::from).toList();
    }

    private Cours charger(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cours", id));
    }

    private void appliquer(Cours cours, CoursRequest req) {
        cours.setCode(req.code());
        cours.setIntitule(req.intitule());
        cours.setCredits(req.credits());
    }

    public CoursResponse trouver(Long id) {
        return CoursResponse.from(charger(id));
    }

    public CoursResponse creer(CoursRequest req) {
        if (repository.existsByCode(req.code())) {
            throw new ConflictException("Le code de cours existe déjà : " + req.code());
        }
        Cours cours = new Cours();
        appliquer(cours, req);
        return CoursResponse.from(repository.save(cours));
    }

    public CoursResponse modifier(Long id, CoursRequest req) {
        Cours cours = charger(id);
        if (repository.existsByCodeAndIdNot(req.code(), id)) {
            throw new ConflictException("Le code " + req.code() + " est déjà utilisé");
        }
        appliquer(cours, req);
        return CoursResponse.from(repository.save(cours));
    }

    public List<CoursResponse> lister(Integer credits) {
        List<Cours> cours = (credits == null)
                ? repository.findAll()
                : repository.findByCredits(credits);
        return cours.stream().map(CoursResponse::from).toList();
    }

    public void supprimer(Long id) {
        charger(id);
        repository.deleteById(id);
    }
}
