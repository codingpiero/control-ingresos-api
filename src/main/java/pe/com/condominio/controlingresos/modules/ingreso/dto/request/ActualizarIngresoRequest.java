package pe.com.condominio.controlingresos.modules.ingreso.dto.request;

public record ActualizarIngresoRequest(
		String tipoIngreso,
		String direccionVisita,
		String placaVehiculo,
		String colorVehiculo,
		Integer cantidadPersonaVehiculo
		) 
{
}
