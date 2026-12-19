package sn.supdeco.academieapi.exception;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ConflictException extends RuntimeException {
    public ConflictException(String message) {
        super(message);
    }
}
