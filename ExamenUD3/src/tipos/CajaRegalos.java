package tipos;

import java.util.Objects;

public class CajaRegalos {

	private final String codigo;
	private String destino;
	private final Integer capacidad;
	private Integer regalos;

	public CajaRegalos(String codigo, String destino, Integer capacidad, Integer regalos) {
		this.codigo = codigo;
		this.destino = destino;
		this.capacidad = capacidad;
		this.regalos = regalos;
	}

	public CajaRegalos(String codigo, String destino, Integer capacidad) {
		this(codigo, destino, capacidad, 0);

	}

	public String getDestino() {
		return destino;
	}

	public void setDestino(String destino) {
		this.destino = destino;
	}

	public String getCodigo() {
		return codigo;
	}

	public Integer getCapacidad() {
		return capacidad;
	}

	public Integer getRegalos() {
		return regalos;
	}

	// meterRegalos

	public Boolean meterRegalos(Integer cantidad) {
		boolean res = false;
		if (capacidad > regalos) {
			res = true;
		}
		return res;
	}

	// sacarRegalos

	public Boolean sacarRegalos(Integer cantidad) {
		boolean res = false;
		if(cantidad > 0 && (cantidad <= capacidad)) {
		res = true;
		}
	return res;

    }
	
	// .getPorcentajeOcupacion
	
	public Double getPorcentajeOcupacion() {
		return getPorcentajeOcupacion() * 100 / 2;
				
	}

	@Override
	public String toString() {
		return "CajaRegalos [codigo=" + codigo + ", destino=" + destino + ", capacidad=" + capacidad + ", regalos="
				+ regalos + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(capacidad, codigo);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		CajaRegalos other = (CajaRegalos) obj;
		return Objects.equals(capacidad, other.capacidad) && Objects.equals(codigo, other.codigo);
	}
	
	


}
