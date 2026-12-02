package pe.com.condominio.controlingresos.modules.ingreso.dto.response;

import java.time.LocalDateTime;

public record ListIngresoResponse(
		Long id,
		LocalDateTime fechaIngreso,
		LocalDateTime fechaSalida,
		String tipoDocumento,
		String numeroDocumento,
		String nombresVisita,
		String apellidosVisita,
		String direccionVisita,
		String placaVehiculo) 
{
}
