package co.com.backend.reactive.r2dbc.repository;

import co.com.backend.reactive.r2dbc.entity.TecnologyData;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import reactor.core.publisher.Mono;

public interface TecnologyR2dbcRepository extends ReactiveCrudRepository<TecnologyData, Long>, ReactiveQueryByExampleExecutor<TecnologyData> {
    Mono<TecnologyData> findByName(String name);
}
