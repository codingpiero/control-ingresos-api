package pe.com.condominio.controlingresos.modules.ingreso.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import pe.com.condominio.controlingresos.modules.ingreso.repository.mapper.IngresoMapper;
import pe.com.condominio.controlingresos.modules.ingreso.repository.model.CrearIngresoModel;
import pe.com.condominio.controlingresos.modules.ingreso.repository.model.IngresoModel;

@Repository
public class IngresoRepository {
	private final JdbcTemplate jdbcTemplate;
	private IngresoMapper ingresoMapper;

	public IngresoRepository(JdbcTemplate jdbcTemplate,IngresoMapper ingresoMapper) {
		this.jdbcTemplate = jdbcTemplate;
		this.ingresoMapper = ingresoMapper;
	}
	

	public Integer crear(CrearIngresoModel model) {
		String sql = """
				INSERT INTO control.ingresos
				(tipo_ingreso,
				tipo_documento,
				numero_documento,
				nombres_visita,
				apellidos_visita,
				direccion_visita,
				placa_vehiculo,
				color_vehiculo,
				cantidad_persona_vehiculo,
				observaciones)
				VALUES
				(?,?,?,?,?,?,?,?,?,?)
				""";

		return jdbcTemplate.update(sql, model.getTipoIngreso(), model.getTipoDocumento(), model.getNumeroDocumento(),
				model.getNombresVisita(), model.getApellidosVisita(), model.getDireccionVisita(),
				model.getPlacaVehiculo(), model.getColorVehiculo(), model.getCantidadPersonaVehiculo(),
				model.getObservaciones());
	}

	public Integer remove(Long id) {
		String sql = """
				UPDATE control.ingresos
				SET
					estado = false
				WHERE
					id = ?
				""";
		return jdbcTemplate.update(sql, id);
	}

	public IngresoModel get(Long id) {
		String sql = """
				select
					id,
					fecha_ingreso,
					fecha_salida,
					tipo_ingreso,
					tipo_documento ,
					numero_documento,
					nombres_visita,
					apellidos_visita,
					direccion_visita,
					placa_vehiculo,
					color_vehiculo,
					cantidad_persona_vehiculo,
					observaciones
				from
					control.ingresos i
				where
					id = ? and
					estado = true
								""";
		
		return jdbcTemplate.query(sql,ingresoMapper,id)
				.stream()
				.findFirst()
				.orElse(null);
	}
}
