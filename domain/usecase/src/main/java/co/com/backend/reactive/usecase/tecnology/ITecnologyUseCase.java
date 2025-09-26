package co.com.backend.reactive.usecase.tecnology;

import co.com.backend.reactive.model.tecnology.Tecnology;
import reactor.core.publisher.Mono;

public interface ITecnologyUseCase {
    Mono<Tecnology> save(Tecnology tecnology);
    Mono<Tecnology> findById(Long id);
}
