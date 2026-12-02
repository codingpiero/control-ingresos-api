package pe.com.condominio.controlingresos.modules.ingreso.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import pe.com.condominio.controlingresos.modules.ingreso.repository.mapper.IngresoMapper;
import pe.com.condominio.controlingresos.modules.ingreso.repository.mapper.ListIngresosMapper;
import pe.com.condominio.controlingresos.modules.ingreso.repository.model.ActualizarFechaSalidaModel;
import pe.com.condominio.controlingresos.modules.ingreso.repository.model.ActualizarIngresoModel;
import pe.com.condominio.controlingresos.modules.ingreso.repository.model.CrearIngresoModel;
import pe.com.condominio.controlingresos.modules.ingreso.repository.model.IngresoModel;
import pe.com.condominio.controlingresos.modules.ingreso.repository.model.ListIngresoModel;

@Repository
public class IngresoRepository {
	private final JdbcTemplate jdbcTemplate;
	private IngresoMapper ingresoMapper;
	private ListIngresosMapper listIngresosMapper;

	public IngresoRepository(JdbcTemplate jdbcTemplate,
			IngresoMapper ingresoMapper,
			ListIngresosMapper lisIngresosMapper) {
		this.jdbcTemplate = jdbcTemplate;
		this.ingresoMapper = ingresoMapper;
		this.listIngresosMapper = lisIngresosMapper;
	}

	public List<ListIngresoModel> list(int limit, int offset) {
		String sql = """
				select
					id,
					fecha_ingreso,
					fecha_salida,
					tipo_documento,
					numero_documento,
					nombres_visita,
					apellidos_visita,
					direccion_visita,
					placa_vehiculo
				from
					control.ingresos i
				where
				estado = true
				order by
					fecha_ingreso desc,
					id desc
				limit ? offset ?
								""";
		return jdbcTemplate.query(sql,listIngresosMapper,limit,offset);
	}
	
	public Long total() {
		String sql = """
				select 
					count(*) as total
				from
					control.ingresos
				where
				estado = true
				""";
		return jdbcTemplate.queryForObject(sql,Long.class);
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

		return jdbcTemplate.query(sql, ingresoMapper, id).stream().findFirst().orElse(null);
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
	
	public Integer updated(ActualizarIngresoModel model) {
		String sql = """
				UPDATE control.ingresos
				SET
					direccion_visita = ?,
					placa_vehiculo = ?,
					color_vehiculo = ?,
					cantidad_persona_vehiculo = ?
				WHERE
				   id = ? AND
				   estado = true
				""";
		return jdbcTemplate.update(sql,
				model.getDireccionVisita(), 
				model.getPlacaVehiculo(),
				model.getColorVehiculo(),
				model.getCantidadPersonaVehiculo(),
				model.getId());
	}
	
	public Integer updatedFechaSalida(ActualizarFechaSalidaModel model) {
		String sql = """
				UPDATE control.ingresos
					SET
					fecha_salida = ?
				WHERE
				   id = ? AND
				   estado = true
				""";
		return jdbcTemplate.update(sql,model.getFechaSalida(),model.getId());
	}
}
