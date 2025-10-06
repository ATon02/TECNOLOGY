package co.com.backend.reactive.usecase.tecnology;

import co.com.backend.reactive.model.tecnology.Tecnology;
import co.com.backend.reactive.model.tecnology.gateways.TecnologyRepository;
import co.com.backend.reactive.usecase.tecnology.exceptions.BusinessException;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import co.com.backend.reactive.usecase.tecnology.enums.TecnologyError;

import java.util.List;
@RequiredArgsConstructor
public class TecnologyUseCase implements ITecnologyUseCase {
    
    private final TecnologyRepository tecnologyRepository;

    @Override
    public Mono<Tecnology> save(Tecnology tecnology) {
        return tecnologyRepository.findByName(tecnology.getName())
                .flatMap(existing -> Mono.<Tecnology>error(new BusinessException(TecnologyError.NAME_ALREADY_EXISTS.getMessage())))
                .switchIfEmpty(tecnologyRepository.save(tecnology));
    }

    @Override
    public Mono<Tecnology> findById(Long id) {
        return tecnologyRepository.findById(id)
            .switchIfEmpty(Mono.error(new BusinessException(TecnologyError.NOT_FOUND.getMessage())));
    }

    @Override
    public Flux<Tecnology> findByIds(List<Long> ids) {
        return tecnologyRepository.findByIds(ids);
    }

    @Override
    public Mono<Void> deleteTecnologiesByIds(List<Long> ids) {
        return tecnologyRepository.deleteTecnologiesByIds(ids);
    }
}
