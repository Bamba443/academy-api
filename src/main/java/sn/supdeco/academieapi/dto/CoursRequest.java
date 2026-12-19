package sn.supdeco.academieapi.dto;

import jakarta.validation.constraints.*;

public record CoursRequest(
        @NotBlank(message = "Le code est obligatoire")
        @Size(max = 20, message = "Le code ne dépasse pas 20 caractères")
        String code,
        @NotBlank(message = "L'intitulé est obligatoire")
        @Size(max = 150)
        String intitule,
        @NotNull(message = "Le nombre de crédits est obligatoire")
        @Min(value = 1, message = "Au moins 1 crédit")
        @Max(value = 30, message = "Au plus 30 crédits")
        Integer credits)
{ }
