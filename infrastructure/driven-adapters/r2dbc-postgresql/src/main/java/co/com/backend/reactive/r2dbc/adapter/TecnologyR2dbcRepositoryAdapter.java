package co.com.backend.reactive.r2dbc.adapter;

import co.com.backend.reactive.model.tecnology.Tecnology;
import co.com.backend.reactive.model.tecnology.gateways.TecnologyRepository;
import co.com.backend.reactive.r2dbc.entity.TecnologyData;
import co.com.backend.reactive.r2dbc.helper.ReactiveAdapterOperations;
import co.com.backend.reactive.r2dbc.repository.TecnologyR2dbcRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Repository
public class TecnologyR2dbcRepositoryAdapter extends ReactiveAdapterOperations<
        Tecnology,
        TecnologyData,
        Long,
        TecnologyR2dbcRepository
        > implements TecnologyRepository {

    public TecnologyR2dbcRepositoryAdapter(TecnologyR2dbcRepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, Tecnology.class));
    }

    @Override
    public Mono<Tecnology> save(Tecnology tecnology) {
        return super.save(tecnology);
    }

    @Override
    public Mono<Tecnology> findByName(String name) {
        return repository.findByName(name).map(this::toEntity);
    }

    @Override
    public Mono<Tecnology> findById(Long id) {
        return repository.findById(id).map(this::toEntity);
    }

    @Override
    public Flux<Tecnology> findByIds(List<Long> ids) {
        return repository.findAllById(ids).map(this::toEntity);
    }

    @Override
    public Mono<Void> deleteTecnologiesByIds(List<Long> ids) {
        return repository.deleteAllById(ids).then();
    }
}
