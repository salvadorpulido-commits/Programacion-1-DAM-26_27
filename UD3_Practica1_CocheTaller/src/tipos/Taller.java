package tipos;

import java.util.ArrayList;
import java.util.List;

public class Taller {

	private String nombre;
	private List<Coche> coches; // La lista es privada y se crea vacía en el constructor; solo se modifica con agregar y eliminarPorId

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

	// Devuelve una copia para que no se pueda modificar la lista interna desde fuera
	
	public List<Coche> getCoches() {
		return new ArrayList<>(coches);
	}

	// No admite coches null ni matrículas repetidas, devuelve true si se ha añadido
	
	public Boolean agregar(Coche coche) {
		if (coche == null || buscarPorId(coche.getMatricula()) != null) {
			return false;
		}
		coches.add(coche);
		return true;
	}

	// Devuelve el coche encontrado o null si no existe
	
	public Coche buscarPorId(String matricula) {
		for (Coche c : coches) {
			if (c.getMatricula().equals(matricula)) {
				return c;
			}
		}
		return null;
	}

	// Devuelve true si el coche existía y se ha eliminado, false si no estaba
	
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

	// Devuelve una lista nueva con los coches de ese estado; la lista original no se modifica
	
	public List<Coche> filtrarPorEstado(Estado estado) {
		List<Coche> res = new ArrayList<>();
		for (Coche c : coches) {
			if (c.getEstado() == estado) {
				res.add(c);

			}

		}
		return res;
	}

	// Devuelve null si el taller está vacío
	
	public Coche obtenerCocheMasCaro() {
		Coche masCaro = null;
		for (Coche c : coches) {
			if (masCaro == null || c.getPrecioEstimado().compareTo(masCaro.getPrecioEstimado()) > 0) {
				masCaro = c;
			}
		}
		return masCaro;
	}
	
	// Devuelve 0.0 si el taller está vacío, para no dividir entre cero
	
	public Double calcularPrecioMedio() {
	    if (coches.isEmpty()) {
	        return 0.0;
	    }
	    Double suma = 0.0;
	    for (Coche c : coches) {
	        suma += c.getPrecioEstimado();
	    }
	    return suma / coches.size();
	}

	// Operación específica del taller: cuenta los coches ya reparados
	
	public Integer contarCochesReparados() {
	    Integer contador = 0;
	    for (Coche c : coches) {
	        if (c.getEstado() == Estado.REPARADO) {
	            contador++;
	        }
	    }
	    return contador;
	}
	
	@Override
	public String toString() {
	    String texto = "Taller " + nombre + " (" + coches.size() + " coches)\n";
	    for (Coche c : coches) {
	        texto = texto + "  " + c + "\n";
	    }
	    return texto;
	}

	private static void validarTexto(String texto, String campo) {
		if (texto == null || texto.isBlank()) {
			throw new IllegalArgumentException(campo + " no puede estar vacio");
		}

	}

}
