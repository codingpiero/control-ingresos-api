package pe.com.condominio.controlingresos.modules.ingreso.rest;


import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import pe.com.condominio.controlingresos.global.response.ApiResponse;
import pe.com.condominio.controlingresos.modules.ingreso.dto.request.ActualizarIngresoRequest;
import pe.com.condominio.controlingresos.modules.ingreso.dto.request.CrearIngresoRequest;
import pe.com.condominio.controlingresos.modules.ingreso.dto.request.IngresoFiltro;
import pe.com.condominio.controlingresos.modules.ingreso.dto.response.IngresoResponse;
import pe.com.condominio.controlingresos.modules.ingreso.service.IngresoService;

@Tag(name = "Ingresos",description = "Registros de ingresos al condominio")
@RestController
@RequestMapping("/api/v1/ingresos")
public class IngresoController {

	private final IngresoService serv;
	
	public IngresoController(IngresoService serv) {
		this.serv = serv;
	}
	
	
	@Operation(summary = "Listar registro de ingresos.")
	@ApiResponses({
		@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200",description = "Se encontraron registros de ingresos."),
		@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400",description = "Los valores enviado en los parametros de la url no son validos.")
	})
	@GetMapping
	public ResponseEntity<ApiResponse<?>> listar(
			@RequestParam(name="page",defaultValue = "1") int page, 
			@RequestParam(name = "limit",defaultValue = "5") int limit,
			@RequestParam(name = "placa",required = false) String placa,
			@RequestParam(name = "nombres",required = false) String nombres,
			@RequestParam(name = "apellidos",required = false) String apellidos,
			@RequestParam(name = "dni",required = false) String dni,
			@RequestParam(name = "ingresoDesde",required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate ingresoDesde,
			@RequestParam(name = "ingresoHasta",required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate ingresoHasta,
			@RequestParam(name = "salidaDesde",required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate salidaDesde,
			@RequestParam(name = "salidaHasta",required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate salidaHasta
			) {
		IngresoFiltro filtro = new IngresoFiltro(
				placa,nombres,apellidos,dni,ingresoDesde,ingresoHasta,salidaDesde,salidaHasta);
		var result = serv.listar(filtro, page, limit);
		var msg = result.total() > 0 ? "Se encontraron resultados" : "No se encontraron resultados.";
		return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.ok(msg,result));
	}
	

	@Operation(summary = "Obtener un registro de ingreso.")
	@ApiResponses({
		@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200",description = "Se encontro un registro de ingreso por su codigo."),
		@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400",description = "Los valores enviado en los parametros de la url no son validos.")
	})
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<?>> get(@PathVariable("id") String id){
		IngresoResponse ingreso = serv.get(id);
		return ResponseEntity.ok(ApiResponse.ok("Se encontraron resultados", ingreso));
	}
	
	@Operation(summary = "Crear un registro de ingreso.")
	@ApiResponses({
		@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201",description = "Registro creado"),
		@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400",description = "Los campos del cuerpo de la peticion no son validos.")
	})
	@PostMapping
	public ResponseEntity<ApiResponse<?>> create(@RequestBody CrearIngresoRequest request) {
		serv.crearIngreso(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Ingreso creado correctamente."));
	}
	
	@Operation(summary = "Actualizar registro de ingreso.")
	@ApiResponses({
		@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "202",description = "Se ha realizado la actualizacion del registro."),
		@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400",description = "Los valores enviado en los parametros de la url o el body de la peticion no son validos.")
	})
	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<?>> update(@PathVariable(name = "id") String id, @RequestBody ActualizarIngresoRequest request) {
		serv.updatedIngreso(id, request);
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(ApiResponse.ok("Ingreso actualizado correctamente"));
	}
	
	@Operation(summary = "Eliminar un registro de ingreso.")
	@ApiResponses({
		@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "204",description = "Ingreso eliminado"),
		@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404",description = "No existe el ingreso")
	})
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<?>> remove(@PathVariable(name = "id") String id){
		serv.removeIngreso(id);
		return ResponseEntity.noContent().build();
	}
	
	@Operation(summary = "Realiza el registro de la fecha de salida.")
	@ApiResponses({
		@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "202",description = "Se realizo el registro de la fecha de salida correctamente."),
		@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400",description = "Los parametros enviados no son validos."),
		@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500",description = "Error internal del servidor(revisar los logs.)")
	})
	@PatchMapping("/{id}")
	public ResponseEntity<ApiResponse<?>> marcarFechaSalida(@PathVariable(name = "id") String id) {
		serv.marcarFechaSalida(id);
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(ApiResponse.ok("Fecha de salida registra correctamente."));
	}
	
}