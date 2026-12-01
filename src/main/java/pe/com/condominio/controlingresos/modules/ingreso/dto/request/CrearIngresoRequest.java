package pe.com.condominio.controlingresos.modules.ingreso.dto.request;

public record CrearIngresoRequest(
		String tipoIngreso,
		String tipoDocumento,
		String numeroDocumento,
		String nombresVisita,
		String apellidosVisita,
		String direccionVisita,
		String placaVehiculo,
		String colorVehiculo,
		Integer cantidadPersonaVehiculo,
		String observaciones
		) 
{
}
