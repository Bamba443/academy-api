package sn.supdeco.academieapi.dto;

import sn.supdeco.academieapi.entity.Cours;

public record CoursResponse(Long id, String code, String intitule, int credits) {
    public static CoursResponse from(Cours cours) {
        return new CoursResponse(
                cours.getId(),
                cours.getCode(),
                cours.getIntitule(),
                cours.getCredits());
    }
}
