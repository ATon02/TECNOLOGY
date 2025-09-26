package co.com.backend.reactive.usecase.tecnology;

import co.com.backend.reactive.model.tecnology.Tecnology;
import co.com.backend.reactive.model.tecnology.gateways.TecnologyRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;
import co.com.backend.reactive.usecase.tecnology.utils.TecnologyValidator;
import co.com.backend.reactive.usecase.tecnology.enums.TecnologyError;
@RequiredArgsConstructor
public class TecnologyUseCase implements ITecnologyUseCase {
    
    private final TecnologyRepository tecnologyRepository;

    @Override
    public Mono<Tecnology> save(Tecnology tecnology) {
        return TecnologyValidator.validate(tecnology)
            .flatMap(t -> tecnologyRepository.findByName(t.getName())
                .flatMap(existing -> Mono.<Tecnology>error(new IllegalArgumentException(TecnologyError.NAME_ALREADY_EXISTS.getMessage())))
                .switchIfEmpty(tecnologyRepository.save(t))
            );
    }

    @Override
    public Mono<Tecnology> findById(Long id) {
        if (id == null || id <= 0) {
            return Mono.error(new IllegalArgumentException(TecnologyError.INVALID_ID.getMessage()));
        }
        return tecnologyRepository.findById(id)
            .switchIfEmpty(Mono.error(new IllegalArgumentException(TecnologyError.NOT_FOUND.getMessage())));
    }
}
