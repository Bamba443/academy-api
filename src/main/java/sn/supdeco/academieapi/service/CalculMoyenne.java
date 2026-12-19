package sn.supdeco.academieapi.service;

import java.util.List;

public final class CalculMoyenne {

    private CalculMoyenne() {
    }

    public static double calculer(List<Double> notes) {
        if (notes == null || notes.isEmpty()) {
            throw new IllegalArgumentException("La liste des notes ne peut pas être vide");
        }
        if (notes.stream().anyMatch(note -> note == null || !Double.isFinite(note))) {
            throw new IllegalArgumentException("Chaque note doit être un nombre fini");
        }
        return notes.stream().mapToDouble(Double::doubleValue).average().orElseThrow();
    }
}
