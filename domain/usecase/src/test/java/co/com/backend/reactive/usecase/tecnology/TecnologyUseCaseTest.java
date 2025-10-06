package co.com.backend.reactive.usecase.tecnology;

import co.com.backend.reactive.model.tecnology.Tecnology;
import co.com.backend.reactive.model.tecnology.gateways.TecnologyRepository;
import co.com.backend.reactive.usecase.tecnology.enums.TecnologyError;
import co.com.backend.reactive.usecase.tecnology.exceptions.BusinessException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TecnologyUseCaseTest {

    @Mock
    TecnologyRepository repository;

    @InjectMocks
    TecnologyUseCase useCase;

    @Test
    void save_ok_whenValidAndUnique() {
        Tecnology tecnology = Tecnology.builder().name("Rust").description("Systems").build();
        when(repository.findByName("Rust")).thenReturn(Mono.empty());
        when(repository.save(any(Tecnology.class))).thenAnswer(inv -> Mono.just(inv.getArgument(0)));

        StepVerifier.create(useCase.save(tecnology))
                .assertNext(saved -> {
                    assert saved.getName().equals("Rust");
                    assert saved.getDescription().equals("Systems");
                })
                .verifyComplete();

        verify(repository).findByName("Rust");
        verify(repository).save(any(Tecnology.class));
    }


    @Test
    void findById_ok_whenTecnologyExists() {
        Long id = 1L;
        Tecnology expectedTecnology = Tecnology.builder()
                .id(id)
                .name("Spring Boot")
                .description("Java framework for building applications")
                .build();

        when(repository.findById(id)).thenReturn(Mono.just(expectedTecnology));

        StepVerifier.create(useCase.findById(id))
                .assertNext(tecnology -> {
                    assert tecnology.getId().equals(id);
                    assert tecnology.getName().equals("Spring Boot");
                    assert tecnology.getDescription().equals("Java framework for building applications");
                })
                .verifyComplete();

        verify(repository).findById(id);
    }

    @Test
    void findById_error_whenTecnologyNotFound() {
        Long id = 999L;

        when(repository.findById(id)).thenReturn(Mono.empty());

        StepVerifier.create(useCase.findById(id))
                .expectErrorMatches(ex -> ex instanceof BusinessException
                        && TecnologyError.NOT_FOUND.getMessage().equals(ex.getMessage()))
                .verify();

        verify(repository).findById(id);
    }

    @Test
    void findByIds_ok_whenTecnologiesExist() {
        List<Long> ids = Arrays.asList(1L, 2L, 3L);
        Tecnology tech1 = Tecnology.builder().id(1L).name("Spring Boot").description("Java framework").build();
        Tecnology tech2 = Tecnology.builder().id(2L).name("React").description("JavaScript library").build();
        Tecnology tech3 = Tecnology.builder().id(3L).name("Docker").description("Container platform").build();

        when(repository.findByIds(ids)).thenReturn(Flux.just(tech1, tech2, tech3));

        StepVerifier.create(useCase.findByIds(ids))
                .expectNext(tech1)
                .expectNext(tech2)
                .expectNext(tech3)
                .verifyComplete();

        verify(repository).findByIds(ids);
    }

    @Test
    void findByIds_ok_whenSomeIdsNotFound() {
        List<Long> ids = Arrays.asList(1L, 999L, 2L);
        Tecnology tech1 = Tecnology.builder().id(1L).name("Spring Boot").description("Java framework").build();
        Tecnology tech2 = Tecnology.builder().id(2L).name("React").description("JavaScript library").build();

        when(repository.findByIds(ids)).thenReturn(Flux.just(tech1, tech2));

        StepVerifier.create(useCase.findByIds(ids))
                .expectNext(tech1)
                .expectNext(tech2)
                .verifyComplete();

        verify(repository).findByIds(ids);
    }


}
