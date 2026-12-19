package sn.supdeco.academieapi.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.supdeco.academieapi.entity.Etudiant;
import sn.supdeco.academieapi.entity.Inscription;
import sn.supdeco.academieapi.exception.ConflictException;
import sn.supdeco.academieapi.exception.ResourceNotFoundException;
import sn.supdeco.academieapi.repository.CoursRepository;
import sn.supdeco.academieapi.repository.EtudiantRepository;
import sn.supdeco.academieapi.repository.InscriptionRepository;

@Service
public class InscriptionService {

    private static final Logger log = LoggerFactory.getLogger(InscriptionService.class);

    private final EtudiantRepository etudiantRepository;
    private final InscriptionRepository inscriptionRepository;
    private final CoursRepository coursRepository;

    public InscriptionService(
            EtudiantRepository etudiantRepository,
            InscriptionRepository inscriptionRepository,
            CoursRepository coursRepository) {
        this.etudiantRepository = etudiantRepository;
        this.inscriptionRepository = inscriptionRepository;
        this.coursRepository = coursRepository;
    }

    @Transactional
    public Inscription inscrire(Long etudiantId, Long coursId) {
        Etudiant etudiant = etudiantRepository.findById(etudiantId)
                .orElseThrow(() -> {
                    log.warn("Inscription refusée : étudiant {} introuvable", etudiantId);
                    return new ResourceNotFoundException("Etudiant", etudiantId);
                });

        if (coursRepository.findById(coursId).isEmpty()) {
            log.warn("Inscription refusée : cours {} introuvable", coursId);
            throw new ResourceNotFoundException("Cours", coursId);
        }

        if (inscriptionRepository.existsByEtudiantIdAndCoursId(etudiantId, coursId)) {
            log.warn("Inscription en doublon refusée : étudiant {}, cours {}",
                    etudiantId, coursId);
            throw new ConflictException("Etudiant déjà inscrit au cours " + coursId);
        }

        Inscription inscription = inscriptionRepository.save(new Inscription(etudiant, coursId));
        log.info("Etudiant {} inscrit au cours {}", etudiantId, coursId);
        return inscription;
    }
}
