package co.com.backend.reactive.api.config;

import co.com.backend.reactive.api.dtos.request.TecnologyRequest;
import co.com.backend.reactive.api.dtos.response.TecnologyResponse;
import co.com.backend.reactive.api.dtos.response.ErrorResponse;
import co.com.backend.reactive.api.dtos.response.BaseResponse;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.PathItem;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.IntegerSchema;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.parameters.Parameter;
import io.swagger.v3.oas.models.parameters.RequestBody;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.responses.ApiResponses;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI apiInfo() {
        return new OpenAPI().info(new Info().title("Tecnology API").version("v1"));
    }

    @Bean
    public GroupedOpenApi publicApi(OpenApiCustomizer customizer) {
        return GroupedOpenApi.builder()
                .group("public")
                .pathsToMatch("/api/v1/**")
                .addOpenApiCustomizer(customizer)
                .build();
    }

    @Bean
    @Primary
    public OpenApiCustomizer customizer() {
        return openApi -> {
            openApi.getComponents()
                    .addSchemas("TecnologyRequest", new Schema<TecnologyRequest>()
                            .addProperty("name", new StringSchema().maxLength(50))
                            .addProperty("description", new StringSchema().maxLength(90)))
                    .addSchemas("TecnologyResponse", new Schema<TecnologyResponse>()
                            .addProperty("id", new IntegerSchema().format("int64"))
                            .addProperty("name", new StringSchema())
                            .addProperty("description", new StringSchema()))
                    .addSchemas("TecnologySuccessResponse", new Schema<BaseResponse<TecnologyResponse>>()
                            .addProperty("status", new IntegerSchema().format("int32"))
                            .addProperty("message", new StringSchema())
                            .addProperty("path", new StringSchema())
                            .addProperty("timestamp", new StringSchema().format("date-time"))
                            .addProperty("data", new Schema<>().$ref("#/components/schemas/TecnologyResponse")))
                    .addSchemas("TecnologyListSuccessResponse", new Schema<BaseResponse<List<TecnologyResponse>>>()
                            .addProperty("status", new IntegerSchema().format("int32"))
                            .addProperty("message", new StringSchema())
                            .addProperty("path", new StringSchema())
                            .addProperty("timestamp", new StringSchema().format("date-time"))
                            .addProperty("data", new Schema<>().type("array").items(new Schema<>().$ref("#/components/schemas/TecnologyResponse"))))
                    .addSchemas("ErrorResponse", new Schema<ErrorResponse>()
                            .addProperty("status", new IntegerSchema().format("int32"))
                            .addProperty("message", new StringSchema())
                            .addProperty("path", new StringSchema())
                            .addProperty("timestamp", new StringSchema().format("date-time")));

            PathItem saveTecnologyPath = new PathItem()
                    .post(new Operation()
                            .operationId("saveTecnology")
                            .tags(List.of("Tecnology"))
                            .summary("Create a new technology")
                            .requestBody(new RequestBody()
                                    .description("Tecnology payload")
                                    .required(true)
                                    .content(new Content().addMediaType("application/json",
                                            new io.swagger.v3.oas.models.media.MediaType()
                                                    .schema(new Schema<>().$ref("#/components/schemas/TecnologyRequest")))))
                            .responses(new ApiResponses()
                                    .addApiResponse("200", new ApiResponse()
                                            .description("Saved technology")
                                            .content(new Content().addMediaType("application/json",
                                                    new io.swagger.v3.oas.models.media.MediaType()
                                                            .schema(new Schema<>().$ref("#/components/schemas/TecnologySuccessResponse")))))
                                    .addApiResponse("400", new ApiResponse()
                                            .description("Validation error")
                                            .content(new Content().addMediaType("application/json",
                                                    new io.swagger.v3.oas.models.media.MediaType()
                                                            .schema(new Schema<>().$ref("#/components/schemas/ErrorResponse"))))))
                    );

            PathItem getTecnologyByIdPath = new PathItem()
                    .get(new Operation()
                            .operationId("getTecnologyById")
                            .tags(List.of("Tecnology"))
                            .summary("Get technology by ID")
                            .description("Retrieve a specific technology by its unique identifier")
                            .addParametersItem(new Parameter()
                                    .name("id")
                                    .in("path")
                                    .required(true)
                                    .description("Technology ID")
                                    .schema(new IntegerSchema().format("int64")))
                            .responses(new ApiResponses()
                                    .addApiResponse("200", new ApiResponse()
                                            .description("Technology found successfully")
                                            .content(new Content().addMediaType("application/json",
                                                    new io.swagger.v3.oas.models.media.MediaType()
                                                            .schema(new Schema<>().$ref("#/components/schemas/TecnologySuccessResponse")))))
                                    .addApiResponse("400", new ApiResponse()
                                            .description("Invalid technology ID format")
                                            .content(new Content().addMediaType("application/json",
                                                    new io.swagger.v3.oas.models.media.MediaType()
                                                            .schema(new Schema<>().$ref("#/components/schemas/ErrorResponse")))))
                                    .addApiResponse("404", new ApiResponse()
                                            .description("Technology not found")
                                            .content(new Content().addMediaType("application/json",
                                                    new io.swagger.v3.oas.models.media.MediaType()
                                                            .schema(new Schema<>().$ref("#/components/schemas/ErrorResponse"))))))
                    );

            PathItem getTecnologiesByIdsPath = new PathItem()
                    .get(new Operation()
                            .operationId("getTecnologiesByIds")
                            .tags(List.of("Tecnology"))
                            .summary("Get technologies by IDs")
                            .description("Retrieve multiple technologies by their unique identifiers passed as query parameters")
                            .addParametersItem(new Parameter()
                                    .name("ids")
                                    .in("query")
                                    .required(true)
                                    .description("Comma-separated list of technology IDs (e.g., 1,2,3)")
                                    .schema(new StringSchema())
                                    .example("1,2,3"))
                            .responses(new ApiResponses()
                                    .addApiResponse("200", new ApiResponse()
                                            .description("Technologies found successfully")
                                            .content(new Content().addMediaType("application/json",
                                                    new io.swagger.v3.oas.models.media.MediaType()
                                                            .schema(new Schema<>().$ref("#/components/schemas/TecnologyListSuccessResponse")))))
                                    .addApiResponse("400", new ApiResponse()
                                            .description("Invalid ID format or missing IDs parameter")
                                            .content(new Content().addMediaType("application/json",
                                                    new io.swagger.v3.oas.models.media.MediaType()
                                                            .schema(new Schema<>().$ref("#/components/schemas/ErrorResponse"))))))
                    );

            PathItem deleteTecnologiesByIdsPath = new PathItem()
                    .delete(new Operation()
                            .operationId("deleteTecnologiesByIds")
                            .tags(List.of("Tecnology"))
                            .summary("Delete technologies by IDs")
                            .description("Delete multiple technologies by their unique identifiers passed as query parameters")
                            .addParametersItem(new Parameter()
                                    .name("ids")
                                    .in("query")
                                    .required(true)
                                    .description("Comma-separated list of technology IDs to delete (e.g., 1,2,3)")
                                    .schema(new StringSchema())
                                    .example("1,2,3"))
                            .responses(new ApiResponses()
                                    .addApiResponse("200", new ApiResponse()
                                            .description("Technologies deleted successfully")
                                            .content(new Content().addMediaType("application/json",
                                                    new io.swagger.v3.oas.models.media.MediaType()
                                                            .schema(new Schema<BaseResponse<Void>>()
                                                                    .addProperty("status", new IntegerSchema().format("int32"))
                                                                    .addProperty("message", new StringSchema())
                                                                    .addProperty("path", new StringSchema())
                                                                    .addProperty("timestamp", new StringSchema().format("date-time"))
                                                                    .addProperty("data", new Schema<>().type("null"))))))
                                    .addApiResponse("400", new ApiResponse()
                                            .description("Invalid ID format or missing IDs parameter")
                                            .content(new Content().addMediaType("application/json",
                                                    new io.swagger.v3.oas.models.media.MediaType()
                                                            .schema(new Schema<>().$ref("#/components/schemas/ErrorResponse"))))))
                    );

            openApi.path("/api/v1/technologies", saveTecnologyPath);
            openApi.path("/api/v1/technologies/{id}", getTecnologyByIdPath);
            openApi.path("/api/v1/technologies/batch", getTecnologiesByIdsPath);
            openApi.path("/api/v1/technologies", deleteTecnologiesByIdsPath);
        };
    }
}
