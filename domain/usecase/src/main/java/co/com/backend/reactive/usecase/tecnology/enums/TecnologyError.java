package co.com.backend.reactive.usecase.tecnology.enums;

public enum TecnologyError {
    NAME_REQUIRED("Name is required"),
    NAME_TOO_LONG("Name must not exceed 50 characters"),
    DESCRIPTION_REQUIRED("Description is required"),
    DESCRIPTION_TOO_LONG("Description must not exceed 90 characters"),
    NAME_ALREADY_EXISTS("Technology name already exists"),
    INVALID_ID("Invalid technology ID"),
    NOT_FOUND("Technology not found");

    private final String message;

    TecnologyError(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
