package utilidades;

import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {

	private static final Properties propiedades = new Properties();

	static {

		try (InputStream input = ConfigManager.class.getClassLoader().getResourceAsStream("tasas.properties")) {

			if (input != null) {

				propiedades.load(input);

			} else {

				throw new RuntimeException("No se encontró tasas.properties");

			}

		} catch (Exception e) {

			e.printStackTrace();

		}

	}

	public static double obtenerUSD_TO_COP() {

		return Double.parseDouble(propiedades.getProperty("USD_TO_COP"));

	}

}
