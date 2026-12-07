package tipos;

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
		
		this.isbn = isbn.trim().toUpperCase(); //Normalizamos mayusculas o espacios
		this.titulo = titulo;
		this.genero = genero;
		this.precio = precio;
		this.prestamos = prestamos;
		this.prestado = false;
		setPrecio(precio); // reutilizamos la validacion del setter
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Genero getGenero() {
		return genero;
	}

	public void setGenero(Genero genero) {
		this.genero = genero;
	}

	public Double getPrecio() {
		return precio;
	}

	public void setPrecio(Double precio) {
		this.precio = precio;
	}

	public int getPrestamos() {
		return prestamos;
	}

	public void setPrestamos(int prestamos) {
		this.prestamos = prestamos;
	}

	public boolean isPrestado() {
		return prestado;
	}

	public void setPrestado(boolean prestado) {
		this.prestado = prestado;
	}

	public String getIsbn() {
		return isbn;
	}
	
	

}
