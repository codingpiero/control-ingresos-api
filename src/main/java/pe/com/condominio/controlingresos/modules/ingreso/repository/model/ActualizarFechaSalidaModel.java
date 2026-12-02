package pe.com.condominio.controlingresos.modules.ingreso.repository.model;

import java.time.LocalDateTime;

public class ActualizarFechaSalidaModel {
	private Long id;
	private LocalDateTime fechaSalida;
	
	public ActualizarFechaSalidaModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ActualizarFechaSalidaModel(Long id, LocalDateTime fechaSalida) {
		super();
		this.id = id;
		this.fechaSalida = fechaSalida;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDateTime getFechaSalida() {
		return fechaSalida;
	}

	public void setFechaSalida(LocalDateTime fechaSalida) {
		this.fechaSalida = fechaSalida;
	}
	
	
}
