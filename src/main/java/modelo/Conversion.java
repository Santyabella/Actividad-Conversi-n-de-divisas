package modelo;

import java.io.Serializable;
import java.util.Objects;

public class Conversion implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private double monto;

    private String monedaOrigen;

    private String monedaDestino;

    private double resultado;

	public Conversion() {
	}

	public Conversion(double monto, String monedaOrigen, String monedaDestino, double resultado) {
		this.monto = monto;
		this.monedaOrigen = monedaOrigen;
		this.monedaDestino = monedaDestino;
		this.resultado = resultado;
	}

	public double getMonto() {
		return monto;
	}

	public void setMonto(double monto) {
		this.monto = monto;
	}

	public String getMonedaOrigen() {
		return monedaOrigen;
	}

	public void setMonedaOrigen(String monedaOrigen) {
		this.monedaOrigen = monedaOrigen;
	}

	public String getMonedaDestino() {
		return monedaDestino;
	}

	public void setMonedaDestino(String monedaDestino) {
		this.monedaDestino = monedaDestino;
	}

	public double getResultado() {
		return resultado;
	}

	public void setResultado(double resultado) {
		this.resultado = resultado;
	}

	@Override
	public int hashCode() {
		return Objects.hash(monedaDestino, monedaOrigen, Double.valueOf(monto), Double.valueOf(resultado));
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Conversion other = (Conversion) obj;
		return Objects.equals(monedaDestino, other.monedaDestino) && Objects.equals(monedaOrigen, other.monedaOrigen)
				&& Double.doubleToLongBits(monto) == Double.doubleToLongBits(other.monto)
				&& Double.doubleToLongBits(resultado) == Double.doubleToLongBits(other.resultado);
	}

	@Override
	public String toString() {
		return "Conversion [monto=" + monto + ", monedaOrigen=" + monedaOrigen + ", monedaDestino=" + monedaDestino
				+ ", resultado=" + resultado + "]";
	}
    
    
}
