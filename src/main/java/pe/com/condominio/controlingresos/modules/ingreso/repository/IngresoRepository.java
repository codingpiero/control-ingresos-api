package pe.com.condominio.controlingresos.modules.ingreso.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import pe.com.condominio.controlingresos.modules.ingreso.dto.request.IngresoFiltro;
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
	private final NamedParameterJdbcTemplate namedJdbcTemplate;
	private IngresoMapper ingresoMapper;
	private ListIngresosMapper listIngresosMapper;

	public IngresoRepository(JdbcTemplate jdbcTemplate,
			IngresoMapper ingresoMapper,
			ListIngresosMapper lisIngresosMapper,
			NamedParameterJdbcTemplate namedJdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
		this.ingresoMapper = ingresoMapper;
		this.listIngresosMapper = lisIngresosMapper;
		this.namedJdbcTemplate = namedJdbcTemplate;
	}

	private static boolean hasText(String s ) {
		return s != null && !s.isBlank();
	}
	private static String like(String s) {
		String e = s.trim()
				.replace("\\", "\\\\")
				.replace("%", "\\%")
				.replace("_", "\\_");
		return "%" + e +"%";
	}
	private StringBuilder buildWhere(IngresoFiltro filtro, MapSqlParameterSource p) {
	    StringBuilder where = new StringBuilder(" WHERE v.estado = true");

	    if (hasText(filtro.placa())) {
	        where.append(" AND REPLACE(v.placa_vehiculo, '-', '') ILIKE :placa");
	        p.addValue("placa", like(filtro.placa().replace("-", "")));
	    }
	    if (hasText(filtro.nombres())) {
	        where.append(" AND v.nombres_visita ILIKE :nombres");
	        p.addValue("nombres", like(filtro.nombres()));
	    }
	    if (hasText(filtro.apellidos())) {
	        where.append(" AND v.apellidos_visita ILIKE :apellidos");
	        p.addValue("apellidos", like(filtro.apellidos()));
	    }
	    if (hasText(filtro.dni())) {
	        where.append(" AND v.numero_documento LIKE :dni");
	        p.addValue("dni", filtro.dni().trim() + "%");
	    }
	    if (filtro.ingresoDesde() != null) {
	        where.append(" AND v.fecha_ingreso >= :ingresoDesde");
	        p.addValue("ingresoDesde", filtro.ingresoDesde().atStartOfDay());
	    }
	    if (filtro.ingresoHasta() != null) {
	        where.append(" AND v.fecha_ingreso < :ingresoHasta");
	        p.addValue("ingresoHasta", filtro.ingresoHasta().plusDays(1).atStartOfDay());
	    }
	    if (filtro.salidaDesde() != null) {
	        where.append(" AND v.fecha_salida >= :salidaDesde");
	        p.addValue("salidaDesde", filtro.salidaDesde().atStartOfDay());
	    }
	    if (filtro.salidaHasta() != null) {
	        where.append(" AND v.fecha_salida < :salidaHasta");
	        p.addValue("salidaHasta", filtro.salidaHasta().plusDays(1).atStartOfDay());
	    }
	    return where;
	}
	public List<ListIngresoModel> list(IngresoFiltro filtro, int page, int limit) {
	    MapSqlParameterSource p = new MapSqlParameterSource();
	    StringBuilder where = buildWhere(filtro, p);	    
	    p.addValue("limit", limit)
	     .addValue("offset", (page - 1) * limit);

	    String sql = "SELECT v.id, v.fecha_ingreso, v.fecha_salida, v.tipo_documento, "
	               + "v.numero_documento, v.nombres_visita, v.apellidos_visita, "
	               + "v.direccion_visita, v.placa_vehiculo "
	               + "FROM control.ingresos v" + where
	               + " ORDER BY v.fecha_ingreso DESC, v.id DESC"
	               + " LIMIT :limit OFFSET :offset";

	    return namedJdbcTemplate.query(sql, p, listIngresosMapper);
	}
	public Long total(IngresoFiltro filtro) {
	    MapSqlParameterSource p = new MapSqlParameterSource();
	    StringBuilder where = buildWhere(filtro, p);

	    String sql = "SELECT COUNT(*) FROM control.ingresos v" + where;
	    return namedJdbcTemplate.queryForObject(sql, p, Long.class);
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
