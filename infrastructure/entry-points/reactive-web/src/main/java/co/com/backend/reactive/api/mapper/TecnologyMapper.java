package co.com.backend.reactive.api.mapper;

import co.com.backend.reactive.api.dtos.request.TecnologyRequest;
import co.com.backend.reactive.api.dtos.response.TecnologyResponse;
import co.com.backend.reactive.model.tecnology.Tecnology;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TecnologyMapper {

	@Mapping(target = "id", ignore = true)
	Tecnology toDomain(TecnologyRequest request);

	TecnologyResponse toResponse(Tecnology domain);
}
