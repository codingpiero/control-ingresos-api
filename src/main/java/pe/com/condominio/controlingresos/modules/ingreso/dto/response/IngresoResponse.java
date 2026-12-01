package pe.com.condominio.controlingresos.modules.ingreso.dto.response;

import java.time.LocalDateTime;

public record IngresoResponse(
		Long id,
		LocalDateTime fechaIngreso,
		LocalDateTime fechaSalida,
		String tipoIngreso,
		String tipoDocumento,
		String numeroDocumento,
		String nombresVisita,
		String apellidosVisita,
		String direccionVisita,
		String placaVehiculo,
		String colorVehiculo,
		Integer cantidadPersonaVehiculo,
		String observaciones) 
{
}
