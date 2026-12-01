package pe.com.condominio.controlingresos.modules.ingreso.repository.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import pe.com.condominio.controlingresos.modules.ingreso.repository.model.ListIngresoModel;

@Component
public class ListIngresosMapper implements RowMapper<ListIngresoModel> {

	@Override
	public ListIngresoModel mapRow(ResultSet rs, int rowNum) throws SQLException {
		// TODO Auto-generated method stub
		Timestamp fechaIngreso = rs.getTimestamp("fecha_ingreso");
		Timestamp fechaSalida = rs.getTimestamp("fecha_salida");
		
		return new ListIngresoModel(
				rs.getLong("id"),
				fechaIngreso == null ? null : fechaIngreso.toLocalDateTime(),
			    fechaSalida == null ? null : fechaSalida.toLocalDateTime(),
				rs.getString("tipo_documento"),
				rs.getString("numero_documento"),
				rs.getString("nombres_visita"),
				rs.getString("apellidos_visita"),
				rs.getString("direccion_visita"),
				rs.getString("placa_vehiculo"));
	}
}
