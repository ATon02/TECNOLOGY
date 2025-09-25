package co.com.backend.reactive.usecase.tecnology;

import co.com.backend.reactive.model.tecnology.Tecnology;
import co.com.backend.reactive.model.tecnology.gateways.TecnologyRepository;
import co.com.backend.reactive.usecase.tecnology.enums.TecnologyError;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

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
    void save_error_whenNameAlreadyExists() {
        Tecnology tecnology = Tecnology.builder().name("Java").description("desc").build();
        when(repository.findByName("Java")).thenReturn(Mono.just(Tecnology.builder().id(1L).name("Java").description("existing").build()));

        StepVerifier.create(useCase.save(tecnology))
                .expectErrorMatches(ex -> ex instanceof IllegalArgumentException
                        && TecnologyError.NAME_ALREADY_EXISTS.getMessage().equals(ex.getMessage()))
                .verify();

        verify(repository).findByName("Java");
        verify(repository, never()).save(any());
    }

    @Test
    void save_error_whenValidatorFails_blankName() {
        Tecnology tecnology = Tecnology.builder().name(" ").description("desc").build();

        StepVerifier.create(useCase.save(tecnology))
                .expectErrorMatches(ex -> ex instanceof IllegalArgumentException
                        && TecnologyError.NAME_REQUIRED.getMessage().equals(ex.getMessage()))
                .verify();

        verify(repository, never()).findByName(any());
        verify(repository, never()).save(any());
    }


    @Test
    void save_error_whenSaveFails_propagates() {
        Tecnology tecnology = Tecnology.builder().name("Elixir").description("BEAM").build();
        when(repository.findByName("Elixir")).thenReturn(Mono.empty());
        when(repository.save(any(Tecnology.class))).thenReturn(Mono.error(new IllegalStateException("save failed")));

        StepVerifier.create(useCase.save(tecnology))
                .expectErrorMatches(ex -> ex instanceof IllegalStateException && ex.getMessage().equals("save failed"))
                .verify();

        verify(repository).findByName("Elixir");
        verify(repository).save(any(Tecnology.class));
    }
}
