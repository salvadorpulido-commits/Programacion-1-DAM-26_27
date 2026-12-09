package tipos;

import java.util.Objects;

public class Libro {

	private final String isbn; // Identificador unico, no lleva setter
	private String titulo;
	private Genero genero; // tipo enum0
	private Double precio;
	private int prestamos; // veces que se ha prestado: solo sube con prestar()
	private boolean prestado;

	public Libro(String isbn, String titulo, Genero genero, Double precio, int prestamos) {

		if (isbn == null || isbn.isBlank()) {
			throw new IllegalArgumentException("El ISBN es obligatorio");
		}

		if (titulo == null || titulo.isBlank()) {
			throw new IllegalArgumentException("El titulo es obligatorio");
		}

		if (genero == null) {
			throw new IllegalArgumentException("El genero es obligatorio");
		}

		if (prestamos < 0) {
			throw new IllegalArgumentException("Los prestamos no pueden ser negativos");

		}

		this.isbn = isbn.trim().toUpperCase(); // Normalizamos mayusculas o espacios
		this.titulo = titulo;
		this.genero = genero;
		this.precio = precio;
		this.prestamos = prestamos;
		this.prestado = false;
		setPrecio(precio); // reutilizamos la validacion del setter
	}

	public Libro(String isbn, String titulo, Genero genero, double precio) {

		this(isbn, titulo, genero, precio, 0);
	}

	public String getIsbn() {
		return isbn;
	}

	public String getTitulo() {
		return titulo;
	}

	public Genero getGenero() {
		return genero;
	}

	public double getPrecio() {
		return precio;
	}

	public int getPrestamos() {
		return prestamos;
	}

	public boolean estaPrestado() {
		return prestado;
	}

	public void setTitulo(String titulo) {
		if (titulo == null || titulo.isBlank()) {
			throw new IllegalArgumentException("El titulo es obligatorio.");
		}
		this.titulo = titulo;
		}
	
	public void setGenero(Genero genero) {
		if (genero == null) {
			throw new IllegalArgumentException("El titulo es obligatorio.");
		}
		this.genero = genero;
	}
	
	public void setPrecio(double precio) {
		if (!Double.isFinite(precio) || precio < 0) {
			throw new IllegalArgumentException("Precio invalido.");
		}
		this.precio = precio;
	}
	
	// Cambio de estado con reglas de negocio
	
	public void prestar() {
		if (prestado) {
			throw new IllegalArgumentException("El libro esta prestado.");
		}
		prestado=true;
		prestamos++;
	}
	
	public void devolver() {
		if (!prestado) {
			throw new IllegalArgumentException("El libro no esta prestado.");
		}
		prestado = false;
	}
	
	// propiedad calculada: no se guarda como atributo, (los libros llevan 4 % de IVA)
	
	public Double getPrecioConIva() {
		return precio * 1.04;
	}

	@Override
	public String toString() {
		return "Libro [isbn=" + isbn + ", titulo=" + titulo + ", genero=" + genero + ", precio=" + precio
				+ ", prestamos=" + prestamos + ", prestado=" + prestado + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(isbn);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Libro other = (Libro) obj;
		return Objects.equals(isbn, other.isbn);
	}
	
	
}

