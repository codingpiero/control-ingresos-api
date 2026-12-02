package pe.com.condominio.controlingresos.modules.ingreso.service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.com.condominio.controlingresos.global.exception.BusinessException;
import pe.com.condominio.controlingresos.global.http.HttpStatus.ErrorCode;
import pe.com.condominio.controlingresos.modules.ingreso.dto.request.ActualizarIngresoRequest;
import pe.com.condominio.controlingresos.modules.ingreso.dto.request.CrearIngresoRequest;
import pe.com.condominio.controlingresos.modules.ingreso.dto.request.IngresoFiltro;
import pe.com.condominio.controlingresos.modules.ingreso.dto.response.IngresoResponse;
import pe.com.condominio.controlingresos.modules.ingreso.dto.response.ListIngresoResponse;
import pe.com.condominio.controlingresos.modules.ingreso.dto.response.PageResponse;
import pe.com.condominio.controlingresos.modules.ingreso.repository.IngresoRepository;
import pe.com.condominio.controlingresos.modules.ingreso.repository.model.ActualizarFechaSalidaModel;
import pe.com.condominio.controlingresos.modules.ingreso.repository.model.ActualizarIngresoModel;
import pe.com.condominio.controlingresos.modules.ingreso.repository.model.CrearIngresoModel;
import pe.com.condominio.controlingresos.modules.ingreso.repository.model.IngresoModel;
import pe.com.condominio.controlingresos.modules.ingreso.repository.model.ListIngresoModel;

@Service
public class IngresoService {
	private final IngresoRepository repo;
	public IngresoService(IngresoRepository repo) {
		this.repo = repo;
	}
	private ListIngresoResponse toResponse(ListIngresoModel m) {
        return new ListIngresoResponse(
                m.getId(),
                m.getFechaIngreso(),
                m.getFechaSalida(),
                m.getTipoDocumento(),
                m.getNumeroDocumento(),
                m.getNombresVisita(),   // modelo: nombresVisita → JSON: nombreVisita
                m.getApellidosVisita(),
                m.getDireccionVisita(),
                m.getPlacaVehiculo());
    }
	@Transactional(readOnly = true)
	public PageResponse<ListIngresoResponse> listar(IngresoFiltro filtro, int page, int limit){
	    page = Math.max(page, 1);
	    limit = Math.min(Math.max(limit, 1), 100);
	    int offset = (page - 1) * limit;
	    List<ListIngresoResponse> data = repo.list(filtro, page, limit)
	    		.stream()
	    		.map(this::toResponse)
	    		.toList();
	    
	    long total = repo.total(filtro);
	    int totalPages = (int) Math.ceil((double) total / limit);
	    
	    
	    return new PageResponse<>(data, page, limit, offset, total, totalPages);
	}
	
	@Transactional(readOnly = true)
	public IngresoResponse get(String id) {
		if(!esLong(id)) {
			throw new BusinessException(ErrorCode.VALIDATION_ERROR,"El codigo no es valido.");
		}
		IngresoModel ingreso =  repo.get(Long.parseLong(id));
		
		if(ingreso == null) {
			throw new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,"El ingreso no existe.");
		}
		return new IngresoResponse(
				ingreso.getId(),
				ingreso.getFechaIngreso(),
				ingreso.getFechaSalida(),
				ingreso.getTipoIngreso(),
				ingreso.getTipoDocumento(),
				ingreso.getNumeroDocumento(),
				ingreso.getNombresVisita(),
				ingreso.getApellidosVisita(),
				ingreso.getDireccionVisita(),
				ingreso.getPlacaVehiculo(),
				ingreso.getColorVehiculo(),
				ingreso.getCantidadPersonaVehiculo(),
				ingreso.getObservaciones());
	}
	
	
	@Transactional
	public void crearIngreso(CrearIngresoRequest request) {
		String tipoIngreso = request.tipoIngreso() == null ? "" : request.tipoIngreso().toUpperCase().trim();
		String tipoDocumento = request.tipoDocumento() == null ? "" : request.tipoDocumento().toUpperCase().trim();
		String numeroDocumento = request.numeroDocumento();
		String nombresVisita = request.nombresVisita() == null ? "" : request.nombresVisita().toLowerCase().trim();
		String apellidosVisita = request.apellidosVisita() == null ? "": request.apellidosVisita().toLowerCase().trim();
		
		if(!List.of("PERSONA","VEHICULO").contains(tipoIngreso)) {
			throw new BusinessException(ErrorCode.VALIDATION_ERROR,"El tipo de ingreso no es valido.");
		}
		if(!List.of("DNI","RUC","CE","PASAPORTE").contains(tipoDocumento)) {
			throw new BusinessException(ErrorCode.VALIDATION_ERROR,"El tipo de documento no es valido.");
		}
		if(nombresVisita.length() < 1) {
			throw new BusinessException(ErrorCode.VALIDATION_ERROR,"Debe ingresar los nombre de la visita.");
		}
		if(apellidosVisita.length() < 1) {
			throw new BusinessException(ErrorCode.VALIDATION_ERROR,"Debe ingresar los apellidos de la visita.");
		}
	
		CrearIngresoModel model = new CrearIngresoModel();
		
		model.setTipoIngreso(tipoIngreso);
		model.setTipoDocumento(tipoDocumento);
		model.setNumeroDocumento(numeroDocumento);
		model.setNombresVisita(nombresVisita);
		model.setApellidosVisita(apellidosVisita);
		model.setDireccionVisita(request.direccionVisita());
		model.setPlacaVehiculo(request.placaVehiculo());
		model.setColorVehiculo(request.colorVehiculo());
		model.setCantidadPersonaVehiculo(request.cantidadPersonaVehiculo());
		model.setObservaciones(request.observaciones());
		
		int filas = repo.crear(model);
		if(filas == 0 || filas != 1) {
			throw new BusinessException(ErrorCode.INTERNAL_ERROR,"No se ha podido realizar el registro.");
		}	
	}
	
	@Transactional
	public void updatedIngreso(String id, ActualizarIngresoRequest request) {
		if(!esLong(id)) {
			throw new BusinessException(ErrorCode.VALIDATION_ERROR,"Codigo del registro invalido.");
		}
		String tipoIngreso = request.tipoIngreso() == null ? null : request.tipoIngreso().toUpperCase().trim();
		String direccionVisita = request.direccionVisita().toLowerCase().trim();
		String placaVehiculo = request.placaVehiculo().toUpperCase().trim();
		String colorVehiculo = request.colorVehiculo().toLowerCase().trim();
		Integer cantidadPersonaVehiculo = request.cantidadPersonaVehiculo();
		
		if(!tipoIngreso.equals("VEHICULO")) {
			throw new BusinessException(ErrorCode.VALIDATION_ERROR,"No puedes actualizar los datos cuando el ingreso es de tipo persona.");
		}
		
		ActualizarIngresoModel model = new ActualizarIngresoModel();
		model.setId(Long.parseLong(id.trim()));
		model.setDireccionVisita(direccionVisita);
		model.setPlacaVehiculo(placaVehiculo);
		model.setColorVehiculo(colorVehiculo);
		model.setCantidadPersonaVehiculo(cantidadPersonaVehiculo);
		int filas= repo.updated(model);
		if(filas == 0 || filas != 1) {
			throw new BusinessException(ErrorCode.INTERNAL_ERROR, "No se ha podido realizar el registro.");
		}	
	}
	
	
	@Transactional
	public void removeIngreso(String id) {
		if(!esLong(id)) {
			throw new BusinessException(ErrorCode.VALIDATION_ERROR,"El codigo no es valido.");
		}
		int filas = repo.remove(Long.parseLong(id));
		if(filas == 0 || filas != 1) {
			throw new BusinessException(ErrorCode.VALIDATION_ERROR,"Registro no eliminado.");
		}
	}
	
	public void marcarFechaSalida(String id) {
		if(!esLong(id)) {
			throw new BusinessException(ErrorCode.VALIDATION_ERROR,"Codigo del registro invalido.");
		}
		
		LocalDateTime ahora = LocalDateTime.ofInstant(Instant.now(),ZoneId.of("America/Lima"));
		ActualizarFechaSalidaModel model = new ActualizarFechaSalidaModel();
		model.setId(Long.parseLong(id));
		model.setFechaSalida(ahora);
		int filas = repo.updatedFechaSalida(model);
		if(filas == 0 || filas != 1) {
			throw new BusinessException(ErrorCode.INTERNAL_ERROR,"Fecha de Salida no registrada");
		}
	}
	
	
	public static boolean esLong(String valor) {
		if(valor == null || valor.isBlank()) return false;
		try {
			Long.parseLong(valor.trim());
			return true;
		} catch (NumberFormatException e) {
			return false;
		}
	}
	
}
