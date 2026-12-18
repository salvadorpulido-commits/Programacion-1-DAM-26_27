package tipos;

import java.util.ArrayList;
import java.util.List;

public class Trineo {

	private final String nombre;
	private final List<CajaRegalos> cajas;

	public Trineo(String nombre, String destino, Integer capacidad, Integer regalos) {
		this.nombre = nombre;
		this.cajas = new ArrayList<>();

	}

	// Crea los getters. getCajas()

	public String getNombre() {
		return nombre;
	}

	// Copia de la lista para no poder modicar la interna

	public List<CajaRegalos> getCajas() {
		return new ArrayList<>(cajas);

	}

	// Buscar caja y num minimo

	public CajaRegalos buscarCaja(String codigo, Integer minimo) {
		CajaRegalos res = null;
		if (codigo != null) {
			for (CajaRegalos c : cajas) {
				if (c.getCodigo().equals(minimo)) {
					res = c;
					break;
				}
			}
		}
		return res;
	}

	// Añade la caja al trineo

	public Boolean agregarCaja(CajaRegalos caja, String Sevilla, String Madrid) {

		boolean res = false;
		if (caja != null && cajas.contains(caja) && (caja.getDestino().equals(Madrid)) || (caja.getDestino().equals(Sevilla))) {
			res = cajas.add(caja);
			res = true;
		}
		return res;
	}
	
	
}
