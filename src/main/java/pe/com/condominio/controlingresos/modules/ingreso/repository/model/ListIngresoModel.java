package pe.com.condominio.controlingresos.modules.ingreso.repository.model;

import java.time.LocalDateTime;

public class ListIngresoModel {
	private Long id;
	private LocalDateTime fechaIngreso;
	private LocalDateTime fechaSalida;
	private String tipoDocumento;
	private String numeroDocumento;
	private String nombresVisita;
	private String apellidosVisita;
	private String direccionVisita;
	private String placaVehiculo;
	public ListIngresoModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ListIngresoModel(Long id, LocalDateTime fechaIngreso, LocalDateTime fechaSalida, String tipoDocumento,
			String numeroDocumento, String nombresVisita, String apellidosVisita, String direccionVisita,
			String placaVehiculo) {
		super();
		this.id = id;
		this.fechaIngreso = fechaIngreso;
		this.fechaSalida = fechaSalida;
		this.tipoDocumento = tipoDocumento;
		this.numeroDocumento = numeroDocumento;
		this.nombresVisita = nombresVisita;
		this.apellidosVisita = apellidosVisita;
		this.direccionVisita = direccionVisita;
		this.placaVehiculo = placaVehiculo;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public LocalDateTime getFechaIngreso() {
		return fechaIngreso;
	}
	public void setFechaIngreso(LocalDateTime fechaIngreso) {
		this.fechaIngreso = fechaIngreso;
	}
	public LocalDateTime getFechaSalida() {
		return fechaSalida;
	}
	public void setFechaSalida(LocalDateTime fechaSalida) {
		this.fechaSalida = fechaSalida;
	}
	public String getTipoDocumento() {
		return tipoDocumento;
	}
	public void setTipoDocumento(String tipoDocumento) {
		this.tipoDocumento = tipoDocumento;
	}
	public String getNumeroDocumento() {
		return numeroDocumento;
	}
	public void setNumeroDocumento(String numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
	}
	public String getNombresVisita() {
		return nombresVisita;
	}
	public void setNombresVisita(String nombresVisita) {
		this.nombresVisita = nombresVisita;
	}
	public String getApellidosVisita() {
		return apellidosVisita;
	}
	public void setApellidosVisita(String apellidosVisita) {
		this.apellidosVisita = apellidosVisita;
	}
	public String getDireccionVisita() {
		return direccionVisita;
	}
	public void setDireccionVisita(String direccionVisita) {
		this.direccionVisita = direccionVisita;
	}
	public String getPlacaVehiculo() {
		return placaVehiculo;
	}
	public void setPlacaVehiculo(String placaVehiculo) {
		this.placaVehiculo = placaVehiculo;
	}
	@Override
	public String toString() {
		return "ListIngresoModel [id=" + id + ", fechaIngreso=" + fechaIngreso + ", fechaSalida=" + fechaSalida
				+ ", tipoDocumento=" + tipoDocumento + ", numeroDocumento=" + numeroDocumento + ", nombresVisita="
				+ nombresVisita + ", apellidosVisita=" + apellidosVisita + ", direccionVisita=" + direccionVisita
				+ ", placaVehiculo=" + placaVehiculo + ", getId()=" + getId() + ", getFechaIngreso()="
				+ getFechaIngreso() + ", getFechaSalida()=" + getFechaSalida() + ", getTipoDocumento()="
				+ getTipoDocumento() + ", getNumeroDocumento()=" + getNumeroDocumento() + ", getNombresVisita()="
				+ getNombresVisita() + ", getApellidosVisita()=" + getApellidosVisita() + ", getDireccionVisita()="
				+ getDireccionVisita() + ", getPlacaVehiculo()=" + getPlacaVehiculo() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
	
	
}
