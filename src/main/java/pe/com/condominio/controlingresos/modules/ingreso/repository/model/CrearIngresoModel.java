package pe.com.condominio.controlingresos.modules.ingreso.repository.model;

public class CrearIngresoModel {
	private String tipoIngreso;
	private String tipoDocumento;
	private String numeroDocumento;
	private String nombresVisita;
	private String apellidosVisita;
	private String direccionVisita;
	private String placaVehiculo;
	private String colorVehiculo;
	private Integer cantidadPersonaVehiculo;
	private String observaciones;
	public CrearIngresoModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public CrearIngresoModel(String tipoIngreso, String tipoDocumento, String numeroDocumento, String nombresVisita,
			String apellidosVisita, String direccionVisita, String placaVehiculo, Integer cantidadPersonaVehiculo,
			String observaciones) {
		super();
		this.tipoIngreso = tipoIngreso;
		this.tipoDocumento = tipoDocumento;
		this.numeroDocumento = numeroDocumento;
		this.nombresVisita = nombresVisita;
		this.apellidosVisita = apellidosVisita;
		this.direccionVisita = direccionVisita;
		this.placaVehiculo = placaVehiculo;
		this.cantidadPersonaVehiculo = cantidadPersonaVehiculo;
		this.observaciones = observaciones;
	}
	
	public String getColorVehiculo() {
		return colorVehiculo;
	}
	public void setColorVehiculo(String colorVehiculo) {
		this.colorVehiculo = colorVehiculo;
	}
	public String getTipoIngreso() {
		return tipoIngreso;
	}
	public void setTipoIngreso(String tipoIngreso) {
		this.tipoIngreso = tipoIngreso;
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
	public Integer getCantidadPersonaVehiculo() {
		return cantidadPersonaVehiculo;
	}
	public void setCantidadPersonaVehiculo(Integer cantidadPersonaVehiculo) {
		this.cantidadPersonaVehiculo = cantidadPersonaVehiculo;
	}
	public String getObservaciones() {
		return observaciones;
	}
	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}
	
	
	
}
