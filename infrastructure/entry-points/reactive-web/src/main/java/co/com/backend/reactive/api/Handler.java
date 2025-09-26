package co.com.backend.reactive.api;

import co.com.backend.reactive.api.dtos.request.TecnologyRequest;
import co.com.backend.reactive.api.dtos.response.BaseResponse;
import co.com.backend.reactive.api.dtos.response.TecnologyResponse;
import co.com.backend.reactive.api.mapper.TecnologyMapper;
import co.com.backend.reactive.model.tecnology.Tecnology;
import co.com.backend.reactive.usecase.tecnology.ITecnologyUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class Handler {
    private final ITecnologyUseCase tecnologyUseCase;
    private final TecnologyMapper mapper;

    public Mono<ServerResponse> saveTecnology(ServerRequest request) {
        return request.bodyToMono(TecnologyRequest.class)
                .map(mapper::toDomain)
                .flatMap(tecnologyUseCase::save)
                .map(mapper::toResponse)
                .flatMap(tecnology -> {
                    BaseResponse<TecnologyResponse> body = BaseResponse.<TecnologyResponse>builder()
                            .status(200)
                            .message("Success")
                            .path(request.path())
                            .timestamp(LocalDateTime.now())
                            .data(tecnology)
                            .build();
                    return ServerResponse.ok()
                            .contentType(MediaType.APPLICATION_JSON)
                            .bodyValue(body);
                });
    }

    public Mono<ServerResponse> getTecnologyById(ServerRequest request) {
        String idTecnology = request.pathVariable("id");
        
        return Mono.fromCallable(() -> Long.parseLong(idTecnology))
                .onErrorMap(NumberFormatException.class, 
                    ex -> new IllegalArgumentException("Invalid technology ID format"))
                .flatMap(tecnologyUseCase::findById)
                .map(mapper::toResponse)
                .flatMap(tecnology -> {
                    BaseResponse<TecnologyResponse> body = BaseResponse.<TecnologyResponse>builder()
                            .status(200)
                            .message("Technology found successfully")
                            .path(request.path())
                            .timestamp(LocalDateTime.now())
                            .data(tecnology)
                            .build();
                    return ServerResponse.ok()
                            .contentType(MediaType.APPLICATION_JSON)
                            .bodyValue(body);
                });
    }
}
