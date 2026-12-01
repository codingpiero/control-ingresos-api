package pe.com.condominio.controlingresos.modules.ingreso.repository.model;

public class ActualizarIngresoModel {
	private Long id;
	private String direccionVisita;
	private String placaVehiculo;
	private String colorVehiculo;
	private Integer cantidadPersonaVehiculo;
	
	public ActualizarIngresoModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ActualizarIngresoModel(String direccionVisita, String placaVehiculo, String colorVehiculo,
			Integer cantidadPersonaVehiculo) {
		super();
		this.direccionVisita = direccionVisita;
		this.placaVehiculo = placaVehiculo;
		this.colorVehiculo = colorVehiculo;
		this.cantidadPersonaVehiculo = cantidadPersonaVehiculo;
	}

	
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public String getColorVehiculo() {
		return colorVehiculo;
	}

	public void setColorVehiculo(String colorVehiculo) {
		this.colorVehiculo = colorVehiculo;
	}

	public Integer getCantidadPersonaVehiculo() {
		return cantidadPersonaVehiculo;
	}

	public void setCantidadPersonaVehiculo(Integer cantidadPersonaVehiculo) {
		this.cantidadPersonaVehiculo = cantidadPersonaVehiculo;
	}
	
	
	
}
