package sn.supdeco.academieapi.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String ressource, Object id) {
        super(ressource+" introuvable "+id);
    }
}
