package pe.com.condominio.controlingresos.modules.ingreso.dto.response;

import java.util.List;

public record PageResponse<T>(
		List<T> data,
		int page,
		int limit,
		int offset,
		long total,
		int totalPages) 
{
}
