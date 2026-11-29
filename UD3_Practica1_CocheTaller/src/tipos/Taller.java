package tipos;

import java.util.List;

import java.util.ArrayList;

public class Taller {

	private String nombre;
	private List<Coche> coches;

	public Taller(String nombre) {
		validarTexto(nombre, "El nombre");
		this.nombre = nombre;
		this.coches = new ArrayList<>();
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		validarTexto(nombre, "El nombre");
		this.nombre = nombre;
	}

	public List<Coche> getCoches() {
		return new ArrayList<>(coches);
	}

	public Boolean agregar(Coche coche) {
		if (coche == null || buscarPorId(coche.getMatricula()) != null) {
			return false;
		}
		coches.add(coche);
		return true;
	}

	public Coche buscarPorId(String matricula) {
		for (Coche c : coches) {
			if (c.getMatricula().equals(matricula)) {
				return c;
			}
		}
		return null;
	}

	public Boolean eliminarPorId(String matricula) {
		Coche c = buscarPorId(matricula);
		if (c == null) {
			return false;
		}
		return coches.remove(c);
	}

	public Integer contarElementos() {
		return coches.size();

	}

	public List<Coche> filtrarPorEstado(Estado estado) {
		List<Coche> res = new ArrayList<>();
		for (Coche c : coches) {
			if (c.getEstado() == estado) {
				res.add(c);

			}

		}
		return res;
	}

	@Override
	public String toString() {
		 StringBuilder sb = new StringBuilder("Taller " + nombre + " (" + coches.size() + " coches)\n");
		    for (Coche c : coches) {
		        sb.append("  ").append(c).append("\n");
		    }
		    return sb.toString();
	}

	private static void validarTexto(String texto, String campo) {
	if(texto==null||texto.isBlank()) {
		throw new IllegalArgumentException(campo + "campo no puede estar vacio");
	}
	
  }

}
