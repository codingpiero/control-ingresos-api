package pe.com.condominio.controlingresos.modules.ingreso.repository.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import pe.com.condominio.controlingresos.modules.ingreso.repository.model.IngresoModel;

@Component
public class IngresoMapper implements RowMapper<IngresoModel> {

	@Override
	public IngresoModel mapRow(ResultSet rs, int rowNum) throws SQLException {
		Timestamp fechaIngreso = rs.getTimestamp("fecha_ingreso");
		Timestamp fechaSalida = rs.getTimestamp("fecha_salida");
		
		return new IngresoModel(
				rs.getLong("id"),
				fechaIngreso == null ? null : fechaIngreso.toLocalDateTime(),
			    fechaSalida == null ? null : fechaSalida.toLocalDateTime(),
				rs.getString("tipo_ingreso"),
				rs.getString("tipo_documento"),
				rs.getString("numero_documento"),
				rs.getString("nombres_visita"),
				rs.getString("apellidos_visita"),
				rs.getString("direccion_visita"),
				rs.getString("placa_vehiculo"),
				rs.getString("color_vehiculo"),
				rs.getObject("cantidad_persona_vehiculo",Integer.class),
				rs.getString("observaciones"));
	}

}
