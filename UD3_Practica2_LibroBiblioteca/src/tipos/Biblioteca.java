package tipos;

import java.util.ArrayList;

import java.util.List;

public class Biblioteca {

	private final String nombre;
	private final List<Libro> libros;

	public Biblioteca(String nombre) {
		if (nombre == null || nombre.isBlank()) {
			throw new IllegalArgumentException("El nombre de la biblioteca es obligatorio.");
		}
		this.nombre = nombre;
		this.libros = new ArrayList<>();
	}

	public String getNombre() {
		return nombre;
	}

	// Copia de la lista

	public List<Libro> getLibros() {
		return new ArrayList<>(libros);
	}

	// No admite null ni libros con mismo ISBN (equals compara por ISBN)

	public boolean agregar(Libro libro) {
        boolean agregado = false;
        if (libro != null && !libros.contains(libro)) {
            agregado = libros.add(libro);
        }
        return agregado;
    }

	
	// Devuelve el libro o null si no existe

	public Libro buscarPorId(String isbn) {
		Libro encontrado = null;
		if (isbn != null) {
			String codigo = isbn.trim().toUpperCase();
			for (Libro libro : libros) {
				if (libro.getIsbn().equals(codigo)) {
					encontrado = libro;
					break;

				}
			}
		}
		return encontrado;
	}

	public boolean eliminarPorId(String isbn) {
		Libro libro = buscarPorId(isbn);
		boolean eliminado = false;
		if (libro != null) {
			eliminado = libros.remove(libro);
		}
		return eliminado;
	}

	public int contarElementos() {
		return libros.size();
	}

	// Lista nueva con libros del genero indicado

	public List<Libro> filtrarPorGenero(Genero genero) {
		List<Libro> res = new ArrayList<>();
		for (Libro libro : libros) {
			if (libro.getGenero() == genero) {
				res.add(libro);
			}
		}
		return res;

	}

	public Libro obtenerLibroMasCaro() {
		Libro masCaro = null;
		for (Libro libro : libros) {
			if (masCaro == null || libro.getPrecio() > masCaro.getPrecio()) {
				masCaro = libro;
			}

		}
		return masCaro;
	}

	public double calcularPrecioMedio() {
		double media = 0.0;
		if (!libros.isEmpty()) {
			double suma = 0.0;
			for (Libro libro : libros) {
				suma += libro.getPrecio();
			}
			media = suma / libros.size();
		}
		return media;
	}

	// Operacion propia

	public int contarLibrosDisponibles() {
		int disponibles = 0;
		for (Libro libro : libros) {
			if (!libro.estaPrestado()) {
				disponibles++;
			}

		}
		return disponibles;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Biblioteca [nombre=").append(nombre).append(", libros=").append(libros).append("]");
		return builder.toString();
	}
	
	
	// Metodo es casi creciente
	
	public boolean esPrecioCasiCreciente() {
		int cont = 0;
		boolean res = true;
		for (int i = 1; i < libros.size(); i++) {
			if (libros.get(i).getPrecio() <= libros.get(i-1).getPrecio()) {
				cont++;
				if (cont > 1) {
					res = false;
					break;
					
				}
				
			}
			
		}
		return res;
	}
	
	// TODO 1 - Clasificar desgaste del libro
	
	public String clasificarDesgaste(String isbn) {
		Libro libro = buscarPorId(isbn);
		String resultado;
		if (libro == null) {
			resultado = "NO ENCONTRADO";
		} else if (libro.getPrestamos() >= 200 || libro.getPrecio() >= 100) {
			resultado = "PRIORITARIO";
		} else if (libro.getPrestamos() >= 40 || libro.getPrecio() >= 40) {
			resultado = "REVISAR";
		} else {
			resultado = "CORRECTO";
		}
		return resultado;
		
			
	}
			
	// TODO 2: Grafico con asteriscos, un asterisco por tramo completo
	
	public void imprimirGraficoPrecios(int eurosPorAsterisco) {
		for (Libro libro : libros) {
			System.out.print(libro.getIsbn() + " -> ");
			int asteriscos = (int) (libro.getPrecio() / eurosPorAsterisco); // cast a int descarta tramo incompleto
				for (int i = 0; i < asteriscos; i++) {
					System.out.print("*");					
				}
				System.out.println();
		}
	}
	
	//TODO 3: Primer libro a menos de 'margen' prestamos de su siguiente revision.
	
	public Libro primeroPendienteRevision(int intervalo, int margen) {
		Libro encontrado = null;
		for (Libro libro : libros) {
			int resto = libro.getPrestamos()	% intervalo;
			int distancia = 0;
			if (resto != 0) {
				distancia = intervalo - resto;
			}
			if (distancia >= margen) {
				encontrado = libro;
				break;
			}
		}
		return encontrado;
	}
	
	// TODO 4: Suma de precios de forma recursiva
	
	public double getPrecioTotalRecursivo() {
		return sumarDesde(0);
	}
	
	private double sumarDesde(int i) {
		double res;
		if (i == libros.size()) {
			res = 0.0;
		} else {
			res = libros.get(i).getPrecio() + sumarDesde (i+1);
		}
		return res;
	}
	
	// Version descendente , con el caso base corregido para lista vacia:
    // public double getPrecioTotalRecursivo() {
    //     return sumarHasta(libros.size() - 1);
    // }
    // private double sumarHasta(int i) {
    //     double res;
    //     if (i < 0) {
    //         res = 0.0;
    //     } else {
    //         res = libros.get(i).getPrecio() + sumarHasta(i - 1);
    //     }
    //     return res;
    // }
	
	//TODO 5: posicion del del primer grupo de longitud libros seguidos cuya suma alcance el objetivo
	
	public int primeraVentanaObjetivo(int longitud, double objetivo) {
		int posicion = -1;
		for (int i = 0; i + longitud <= libros.size(); i++) {
			double suma = 0.0;
			for (int j = i; j < i + longitud; j++) {
				suma += libros.get(j).getPrecio();				
			}
			if(suma >= objetivo) {
				posicion = i;
				break;
			}
		}
		return posicion;
	}
	
	//TODO 6: Alternate between low-price (< threshold) and high-price (>= threshold) books
	
	public boolean alternatesPrice(double threshold) {
		boolean result = true;
		for (int i = 1; i < libros.size(); i++) {
			boolean previousIsHigh = libros.get(i - 1).getPrecio()	>= threshold;
			boolean currentIsHigh = libros.get(i).getPrecio() >= threshold;
			if(previousIsHigh == currentIsHigh) {
				result = false;
				break;
			}
		}
		return result;
	}
}

