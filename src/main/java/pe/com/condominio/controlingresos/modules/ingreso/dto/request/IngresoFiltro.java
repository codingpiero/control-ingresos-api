package pe.com.condominio.controlingresos.modules.ingreso.dto.request;

import java.time.LocalDate;

public record IngresoFiltro(
		String placa,
		String nombres,
		String apellidos,
		String dni,
		LocalDate ingresoDesde,
		LocalDate ingresoHasta,
		LocalDate salidaDesde,
		LocalDate salidaHasta) 
{
}
