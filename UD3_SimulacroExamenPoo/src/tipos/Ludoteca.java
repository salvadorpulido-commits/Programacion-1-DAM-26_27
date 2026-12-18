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
		Videojuego res = null;
		if (codigo != null) {
			for (Videojuego v : videojuegos) {
				if (v.getCodigo().equals(codigo)) {
					res = v;
					break;

				}
			}
		}
		return res;
	}

	// Agregar videojuego y comprobar duplicados

	public boolean agregarVideojuego(Videojuego videojuego) {
		Boolean res = false;
		if (videojuego != null && buscarVideojuego(videojuego.getCodigo()) == null) {
			videojuegos.add(videojuego);
			res = true;

		}
		return res;

	}

	// Implementar contar videojuego

	public Integer contarVideojuegos() {
		return videojuegos.size();
	}

	// Nueva lista con los videojuegos no jugados

	public List<Videojuego> obtenerPendientes() {
		List<Videojuego> res = new ArrayList<Videojuego>();
		for (Videojuego v : videojuegos) {
			if (!v.getCompletado()) {
				res.add(v);

			}
		}
		return res;
	}

	// metodo masJugado

	public Videojuego masJugado() {
		Videojuego res = null;
		for (Videojuego v : videojuegos) {
			if (res == null || v.getMinutosJugados() > res.getMinutosJugados()) {
				res = v;

			}

		}
		return res;
	}

	// Contar parejas

	public Integer contarParejas(Integer objetivo) {
		Integer res = 0;
		for (int i = 0; i < videojuegos.size(); i++) {
			// j empieza en i+1, asi no se empareja un juego consigo mismo
			// y la pareja (A,B) se cuenta una vez sin repetir (B,A)
			for (int j = 1; j < videojuegos.size(); j++) {
				Videojuego unVideojuego = videojuegos.get(i);
				Videojuego otroVideojuego = videojuegos.get(j);
				if (objetivo.equals(unVideojuego.getMinutosJugados()+otroVideojuego.getMinutosJugados())) {
					res++;
				}
			}

		}
		return res;
	}

	// mayor racha creciente

	public Integer mayorRachaCreciente() {
		Integer mejor = 0;
		Integer actual = 0;
		for (Integer i = 0; i < videojuegos.size(); i++) {
			if (i> 0 && videojuegos.get(i).getMinutosJugados() 
				> videojuegos.get(i-1).getMinutosJugados()) {
				actual++;  //sigue creciendo, la racha se alarga
			} else {
				actual = 1;  // empieza racha nueva (o si no crece)

			}
			if (actual > mejor) {
				mejor = actual; // se comprueba en cada paso, asi tambien cuenta la racha final
			}
			
		}
			return mejor;
	}
	
	// Contar completados recursivo
	
		
		
	public Integer contarCompletadosRecursivo() {

	    return contarCompletadosRecursivo(0);
	}

	private Integer contarCompletadosRecursivo(int i) {

	    int contador = 0;

	    // Caso base: hemos llegado al final de la lista.
	    if (i == videojuegos.size()) {
	        contador = 0;
	    } else {

	        // Caso recursivo: contamos el videojuego actual
	        // si está completado y continuamos con el siguiente.
	        if (videojuegos.get(i).getCompletado()) {
	            contador = 1 + contarCompletadosRecursivo(i + 1);
	        } else {//en este caso no sumamos pero aun asi hay q pasar al siguiente.
	            contador = contarCompletadosRecursivo(i + 1);
	        }
	    }

	    return contador;
	}
	
	//	suma recursivo
	//	
	//	public Integer sumarPrestamosRecursivo() {
	//		return sumarPrestamosRecursivo(0);
	//	}
	//
	//	private Integer sumarPrestamosRecursivo(int i) {
	//		Integer suma = 0;
	//
	//		// Caso base: hemos llegado al final de la lista.
	//		if (i == libros.size()) {
	//			suma = 0;
	//		} else {
	//			// Caso recursivo: el libro actual mas la suma de los siguientes.
	//			suma = libros.get(i).getPrestamos() + sumarPrestamosRecursivo(i + 1);
	//		}
	//
	//		return suma;
	//	}
	
	// First videogame with more minutes played than the previous and the next one
	
	 public Videojuego firstLocalMaximum() {
	        Videojuego result = null;
	        // The first and last games can't be local maxima, so we skip them.
	        // With fewer than three games the loop never runs and we return null.
	        for (Integer i = 1; i < videojuegos.size() - 1; i++) {
	            Integer previous = videojuegos.get(i - 1).getMinutosJugados();
	            Integer current = videojuegos.get(i).getMinutosJugados();
	            Integer next = videojuegos.get(i + 1).getMinutosJugados();
	            if (current > previous && current > next) {
	                result = videojuegos.get(i);
	                break; // stop at the first one
	            }
	        }
	        return result;
	    }
	 
	 //Buscar minimo 
	 
	// Primer libro con menos prestamos que el anterior y que el siguiente
	// public Libro primerMinimoLocal() {
	// Libro resultado = null;
	//  El primer y el ultimo libro no pueden ser minimos locales, asi que los saltamos.
	//  Con menos de tres libros el bucle no se ejecuta y devolvemos null.
	// 	for (int i = 1; i < libros.size() - 1; i++) {
	// 		Integer anterior = libros.get(i - 1).getPrestamos();
	// 		Integer actual = libros.get(i).getPrestamos();
	// 		Integer siguiente = libros.get(i + 1).getPrestamos();
	// 		if (actual < anterior && actual < siguiente) {
	//			resultado = libros.get(i);
	// 			break; // paramos en el primero que encontremos
	// 		}
	// 	}
	// 	return resultado;
	//  }
	 
	
	 
	 
	 //	 contar parejas en ingles
	 
	// Number of pairs of books whose loans add up exactly to the target
	//	 public Integer countPairs(Integer target) {
	//	 	Integer result = 0;
	//	 	for (int i = 0; i < libros.size(); i++) {
	//	 		// j starts at i + 1: a book is never paired with itself
	//	 		// and each pair (A,B) is counted once, not again as (B,A)
	//	 		for (int j = i + 1; j < libros.size(); j++) {
	//	 			Integer first = libros.get(i).getPrestamos();
	//	 			Integer second = libros.get(j).getPrestamos();
	//	 			if (target.equals(first + second)) {
	//	 				result++;
	//	 			}
	//	 		}
	//	 	}
	//	 	return result;
	//	 }
	 
	 
	 
}
