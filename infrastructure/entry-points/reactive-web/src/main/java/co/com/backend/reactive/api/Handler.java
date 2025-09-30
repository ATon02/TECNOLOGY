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
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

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

    public Mono<ServerResponse> getTecnologiesByIds(ServerRequest request) {
        String idsParam = request.queryParam("ids").orElse("");
        return Mono.fromCallable(() -> {
                    if (idsParam.isEmpty()) {
                        throw new IllegalArgumentException("IDs parameter is required");
                    }
                    return Arrays.stream(idsParam.split(","))
                            .map(String::trim)
                            .map(Long::parseLong)
                            .collect(Collectors.toList());
                })
                .onErrorMap(NumberFormatException.class, 
                    ex -> new IllegalArgumentException("Invalid ID format in parameters"))
                .flatMapMany(tecnologyUseCase::findByIds)
                .map(mapper::toResponse)
                .collectList()
                .flatMap(technologies -> {
                    BaseResponse<List<TecnologyResponse>> body = BaseResponse.<List<TecnologyResponse>>builder()
                            .status(200)
                            .message("Technologies found successfully")
                            .path(request.path())
                            .timestamp(LocalDateTime.now())
                            .data(technologies)
                            .build();
                    return ServerResponse.ok()
                            .contentType(MediaType.APPLICATION_JSON)
                            .bodyValue(body);
                });
    }

    public Mono<ServerResponse> deleteTecnologyByIds(ServerRequest request) {
        String idsParam = request.queryParam("ids").orElse("");
        return Mono.fromCallable(() -> {
                    if (idsParam.isEmpty()) {
                        throw new IllegalArgumentException("IDs parameter is required");
                    }
                    return Arrays.stream(idsParam.split(","))
                            .map(String::trim)
                            .map(Long::parseLong)
                            .collect(Collectors.toList());
                })
                .onErrorMap(NumberFormatException.class, 
                    ex -> new IllegalArgumentException("Invalid ID format in parameters"))
                .flatMap(tecnologyUseCase::deleteTecnologiesByIds)
                .then(Mono.defer(() -> {
                    BaseResponse<Void> body = BaseResponse.<Void>builder()
                            .status(200)
                            .message("Tecnologies deleted successfully")
                            .path(request.path())
                            .timestamp(LocalDateTime.now())
                            .data(null)
                            .build();
                    return ServerResponse.ok()
                            .contentType(MediaType.APPLICATION_JSON)
                            .bodyValue(body);
                }));
    }
    
}
