package sn.supdeco.academieapi.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.supdeco.academieapi.config.AcademieProperties;
import sn.supdeco.academieapi.service.Notificateur;

@RestController
@RequestMapping("/api/ping")
public class PingController {

    private final AcademieProperties props;
    private final Notificateur notificateur;

    public PingController(AcademieProperties props, Notificateur notificateur) {
        this.props = props;
        this.notificateur = notificateur;
    }

    @GetMapping
    public PingResponse ping() {
        notificateur.envoyer("admin@supdeco.sn", "Ping reçu");
        return new PingResponse(props.nom(), props.anneeUniversitaire(), "OK");
    }

    public record PingResponse(String application, String anneeUniversitaire, String statut) {
    }
}
