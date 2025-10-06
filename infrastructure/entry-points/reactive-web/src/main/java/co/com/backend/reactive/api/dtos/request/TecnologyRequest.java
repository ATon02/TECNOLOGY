package co.com.backend.reactive.api.dtos.request;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.NotBlank;

@Getter
@Setter
public class TecnologyRequest {
    @NotBlank(message = "Name cannot be blank")
    @Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters")
    private String name;
    @NotBlank(message = "Description cannot be blank")
    @Size(min = 3, max = 90, message = "Description must be between 3 and 50 characters")
    private String description;
}
