package co.com.backend.reactive.api;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RequestPredicates.DELETE;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {
    @Bean
    public RouterFunction<ServerResponse> routerFunction(Handler handler) {
        return route(POST("/api/v1/technologies"), handler::saveTecnology)
                .andRoute(GET("/api/v1/technologies/batch"), handler::getTecnologiesByIds)
                .andRoute(GET("/api/v1/technologies/{id}"), handler::getTecnologyById)
                .andRoute(DELETE("/api/v1/technologies"), handler::deleteTecnologyByIds);
    }
}
