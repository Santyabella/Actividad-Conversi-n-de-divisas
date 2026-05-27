package controlador;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import modelo.Conversion;
import servicio.ConversionServicio;

@Named("dto")
@SessionScoped

public class ConversionBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private String resultadoTexto;

	private Conversion conversion = new Conversion();

	private List<Conversion> historial = new LinkedList<>();

	@Inject
	private ConversionServicio conversorService;

	public void convertir() {

		System.out.println("Bean Origen: " + conversion.getMonedaOrigen());

		System.out.println("Bean Destino: " + conversion.getMonedaDestino());

		double resultado = conversorService.convertir(conversion.getMonto(), conversion.getMonedaOrigen(),
				conversion.getMonedaDestino());

		Conversion nuevaConversion = new Conversion(conversion.getMonto(), conversion.getMonedaOrigen(),
				conversion.getMonedaDestino(), resultado);

		historial.add(0, nuevaConversion);

		if (historial.size() > 5) {

			historial.remove(5);

		}
		
		conversion.setResultado(resultado);

		resultadoTexto =  conversion.getMonto()+ " "+ conversion.getMonedaOrigen()+ " = "+ resultado+ " "+ conversion.getMonedaDestino();

	}

	public Conversion getConversion() {

		return conversion;

	}

	public void setConversion(Conversion conversion) {

		this.conversion = conversion;

	}

	public List<Conversion> getHistorial() {

		return historial;

	}

	public void setHistorial(List<Conversion> historial) {

		this.historial = historial;

	}

	public String getResultadoTexto() {
		return resultadoTexto;
	}

	public void setResultadoTexto(String resultadoTexto) {
		this.resultadoTexto = resultadoTexto;
	}
	
	

}
