package co.com.backend.reactive.model.tecnology.gateways;

import co.com.backend.reactive.model.tecnology.Tecnology;
import reactor.core.publisher.Mono;

public interface TecnologyRepository {
    Mono<Tecnology> save(Tecnology tecnology);
    Mono<Tecnology> findByName(String name);
    Mono<Tecnology> findById(Long id);
}
