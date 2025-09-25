package co.com.backend.reactive.api.dtos.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class TecnologyResponse {
    private Long id;
    private String name;
    private String description;
}
