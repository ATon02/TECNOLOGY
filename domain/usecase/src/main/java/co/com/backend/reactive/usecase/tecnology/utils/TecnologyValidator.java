package co.com.backend.reactive.usecase.tecnology.utils;

import co.com.backend.reactive.model.tecnology.Tecnology;
import co.com.backend.reactive.usecase.tecnology.enums.TecnologyError;
import reactor.core.publisher.Mono;

public class TecnologyValidator {
    public static Mono<Tecnology> validate(Tecnology tecnology) {
        if (tecnology.getName() == null || tecnology.getName().trim().isEmpty()) {
            return Mono.error(new IllegalArgumentException(TecnologyError.NAME_REQUIRED.getMessage()));
        }
        if (tecnology.getName().length() > 50) {
            return Mono.error(new IllegalArgumentException(TecnologyError.NAME_TOO_LONG.getMessage()));
        }
        if (tecnology.getDescription() == null || tecnology.getDescription().trim().isEmpty()) {
            return Mono.error(new IllegalArgumentException(TecnologyError.DESCRIPTION_REQUIRED.getMessage()));
        }
        if (tecnology.getDescription().length() > 90) {
            return Mono.error(new IllegalArgumentException(TecnologyError.DESCRIPTION_TOO_LONG.getMessage()));
        }
        return Mono.just(tecnology);
    }
}
