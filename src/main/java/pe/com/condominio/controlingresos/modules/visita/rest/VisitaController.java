package pe.com.condominio.controlingresos.modules.visita.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Visitas",description = "Registros de visitas al condominio")
@RestController
@RequestMapping("/api/v1/visitas")
public class VisitaController {
	@Operation(summary = "")
	@GetMapping
	public String listar() {
		return "listar visitas.";
	}
}
