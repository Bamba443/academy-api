package sn.supdeco.academieapi.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import sn.supdeco.academieapi.dto.CoursRequest;
import sn.supdeco.academieapi.dto.CoursResponse;
import sn.supdeco.academieapi.service.CoursService;

import java.net.URI;
import java.util.List;

@Tag(name = "Cours", description = "Gestion du catalogue des cours")
@RestController
@RequestMapping("/api/cours")
@Validated
public class CoursController {

    private final CoursService service;

    public CoursController(CoursService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public CoursResponse trouver(@PathVariable @Positive Long id) {
        return service.trouver(id);
    }

    @Operation(summary = "Crée un cours")
    @ApiResponse(responseCode = "201", description = "Cours créé")
    @ApiResponse(responseCode = "409", description = "Code de cours déjà utilisé")
    @PostMapping
    public ResponseEntity<CoursResponse> creer(@Valid @RequestBody CoursRequest req) {
        CoursResponse cree = service.creer(req);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(cree.id()).toUri();
        return ResponseEntity.created(location).body(cree); // 201 + Location
    }

    @PutMapping("/{id}")
    public CoursResponse modifier(@PathVariable @Positive Long id, 
        @Valid @RequestBody CoursRequest req) {
        return service.modifier(id, req);
    }

    @GetMapping
    public List<CoursResponse> lister(
            @RequestParam(required = false) @Min(1) @Max(30) Integer credits) {
        return service.lister(credits);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable @Positive Long id) {
        service.supprimer(id);
    }
}
