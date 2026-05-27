package servicio;

import jakarta.enterprise.context.ApplicationScoped;
import utilidades.ConfigManager;

@ApplicationScoped
public class ConversionServicio {

	public double convertir(double monto, String origen, String destino) {

		System.out.println("Origen: " + origen);

		System.out.println("Destino: " + destino);

		double tasa = ConfigManager.obtenerUSD_TO_COP();

		if ("COP".equals(origen) && "USD".equals(destino)) {

			return monto / tasa;

		}

		if ("USD".equals(origen) && "COP".equals(destino)) {

			return monto * tasa;

		}

		return monto;
	}

}
