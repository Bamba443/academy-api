package sn.supdeco.academieapi.entity;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "inscriptions", uniqueConstraints =
        @UniqueConstraint(name = "uk_inscription_etudiant_cours",
                columnNames = {"etudiant_id", "cours_id"}))
public class Inscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "etudiant_id", nullable = false)
    private Etudiant etudiant;

    @Column(name = "cours_id", nullable = false)
    private Long coursId;

    @Column(nullable = false)
    private Instant dateInscription;

    protected Inscription() {
    }

    public Inscription(Etudiant etudiant, Long coursId) {
        this.etudiant = etudiant;
        this.coursId = coursId;
        this.dateInscription = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public Long getCoursId() {
        return coursId;
    }

    public Instant getDateInscription() {
        return dateInscription;
    }
}
