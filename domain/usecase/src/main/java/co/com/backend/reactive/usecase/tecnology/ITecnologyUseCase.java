package co.com.backend.reactive.usecase.tecnology;

import co.com.backend.reactive.model.tecnology.Tecnology;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface ITecnologyUseCase {
    Mono<Tecnology> save(Tecnology tecnology);
    Mono<Tecnology> findById(Long id);
    Flux<Tecnology> findByIds(List<Long> ids);
    Mono<Void> deleteTecnologiesByIds(List<Long> ids);

}
