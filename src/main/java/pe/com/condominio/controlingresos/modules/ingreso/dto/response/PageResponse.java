package pe.com.condominio.controlingresos.modules.ingreso.dto.response;

import java.util.List;

public record PageResponse<T>(
		List<T> data,
		int limit,
		int offset,
		long total,
		int totalPages) 
{
}
