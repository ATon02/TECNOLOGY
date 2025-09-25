package co.com.backend.reactive.usecase.tecnology.utils;

import co.com.backend.reactive.model.tecnology.Tecnology;
import co.com.backend.reactive.usecase.tecnology.enums.TecnologyError;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.test.StepVerifier;

@ExtendWith(MockitoExtension.class)
class TecnologyValidatorTest {

        private static boolean hasMessage(Throwable ex, String message) {
                return ex.getMessage() != null && ex.getMessage().equals(message);
        }

    @Test
    void validate_ok_whenValidTecnology() {
        Tecnology tecnology = Tecnology.builder().name("Kotlin").description("JVM language").build();
        StepVerifier.create(TecnologyValidator.validate(tecnology))
                .expectNext(tecnology)
                .verifyComplete();
    }

    @Test
    void validate_error_whenNameMissing() {
        Tecnology tecnology = Tecnology.builder().name(" ").description("desc").build();
        StepVerifier.create(TecnologyValidator.validate(tecnology))
                .expectErrorMatches(ex -> ex instanceof IllegalArgumentException
                        && hasMessage(ex, TecnologyError.NAME_REQUIRED.getMessage()))
                .verify();
    }

    @Test
    void validate_error_whenNameTooLong() {
        String longName = "x".repeat(51);
        Tecnology tecnology = Tecnology.builder().name(longName).description("desc").build();
        StepVerifier.create(TecnologyValidator.validate(tecnology))
                .expectErrorMatches(ex -> ex instanceof IllegalArgumentException
                        && hasMessage(ex, TecnologyError.NAME_TOO_LONG.getMessage()))
                .verify();
    }

    @Test
    void validate_error_whenDescriptionMissing() {
        Tecnology tecnology = Tecnology.builder().name("Java").description(" ").build();
        StepVerifier.create(TecnologyValidator.validate(tecnology))
                .expectErrorMatches(ex -> ex instanceof IllegalArgumentException
                        && hasMessage(ex, TecnologyError.DESCRIPTION_REQUIRED.getMessage()))
                .verify();
    }

    @Test
    void validate_error_whenDescriptionTooLong() {
        String longDesc = "y".repeat(91);
        Tecnology tecnology = Tecnology.builder().name("Java").description(longDesc).build();
        StepVerifier.create(TecnologyValidator.validate(tecnology))
                .expectErrorMatches(ex -> ex instanceof IllegalArgumentException
                        && hasMessage(ex, TecnologyError.DESCRIPTION_TOO_LONG.getMessage()))
                .verify();
    }

    @Test
    void validate_error_whenNameNull() {
        Tecnology tecnology = Tecnology.builder().name(null).description("desc").build();
        StepVerifier.create(TecnologyValidator.validate(tecnology))
                .expectErrorMatches(ex -> ex instanceof IllegalArgumentException
                        && hasMessage(ex, TecnologyError.NAME_REQUIRED.getMessage()))
                .verify();
    }

    @Test
    void validate_error_whenDescriptionNull() {
        Tecnology tecnology = Tecnology.builder().name("Java").description(null).build();
        StepVerifier.create(TecnologyValidator.validate(tecnology))
                .expectErrorMatches(ex -> ex instanceof IllegalArgumentException
                        && hasMessage(ex, TecnologyError.DESCRIPTION_REQUIRED.getMessage()))
                .verify();
    }

    @Test
    void validate_ok_whenNameAtMaxBoundary() {
        String name50 = "n".repeat(50);
        Tecnology tecnology = Tecnology.builder().name(name50).description("ok").build();
        StepVerifier.create(TecnologyValidator.validate(tecnology))
                .expectNext(tecnology)
                .verifyComplete();
    }

    @Test
    void validate_ok_whenDescriptionAtMaxBoundary() {
        String desc90 = "d".repeat(90);
        Tecnology tecnology = Tecnology.builder().name("Java").description(desc90).build();
        StepVerifier.create(TecnologyValidator.validate(tecnology))
                .expectNext(tecnology)
                .verifyComplete();
    }
}
