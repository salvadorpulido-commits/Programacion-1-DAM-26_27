package tipos;

import java.util.ArrayList;
import java.util.List;

public class Ludoteca {

	private String nombre;
	private List<Videojuego> videojuegos;

	public Ludoteca(String nombre) {
		this.nombre = nombre;
		this.videojuegos = new ArrayList<>(); // Se crea lista dentro

	}

	public String getNombre() {
		return nombre;
	}

	// Hacemos una copia de la lista para no modificar la interna

	public List<Videojuego> getVideojuegos() {
		return new ArrayList<>(videojuegos);

	}

	// Busca videojuego por codigo

	public Videojuego buscarVideojuego(String codigo) {
		Videojuego encontrado = null;
		if (codigo != null) {
			for (Videojuego v : videojuegos) {
				if (v.getCodigo().equals(codigo)) {
					encontrado = v;
					break;

				}
			}
		}
		return encontrado;
	}

	// Agregar videojuego y comprobar duplicados

	public boolean agregarVideojuego(Videojuego videojuego) {
		Boolean agregado = false;
		if (videojuego != null && buscarVideojuego(videojuego.getCodigo()) == null) {
			videojuegos.add(videojuego);
			agregado = true;

		}
		return agregado;

	}

	// Implementar contar videojuego

	public Integer contarVideojuegos() {
		return videojuegos.size();
	}

	// Nueva lista con los videojuegos no jugados
	
	public List<Videojuego> obtenerPendientes() {
		List<Videojuego> pendientes = new ArrayList<>();
		for (Videojuego v : videojuegos) {
			if (!v.getCompletado()) {
				pendientes.add(v);
				
			}
		}
		return pendientes;
	}
	
	// metodo masJugado
	
	public Videojuego masJugado() {
		Videojuego mejor = null;
		for (Videojuego v : videojuegos) {
			if (mejor == null || v.getMinutosJugados() > mejor.getMinutosJugados()) {
				mejor = v;
				
			}
			
		}
		return mejor;
	}
	
	// Contar parejas 
}
