package tipos;

public class Disco {
	
	private final String referencia; // id, fial va sin setter
	private String artista;
	private String titulo;
	private Formato formato;
	private Double precio;
	private int stock; // ud en tienda: baja con vender()
	private int ventas; // ud vendidas: sube con vender()
	
	public Disco(String referencia, String artista, String titulo, Formato formato, Double precio, int stock,
			int ventas) {
		
		if (referencia == null || referencia.isBlank()) {
			throw new IllegalArgumentException("La referencia es obligatoria.");
			
		}
		
		if (artista == null || artista.isBlank()) {
			throw new IllegalArgumentException("El artista es obligatorio.");
			
		}
		
		if (titulo == null || titulo.isBlank()) {
			throw new IllegalArgumentException("EL titulo es obligatorio.");
		}
		
		if (formato == null) {
			throw new IllegalArgumentException("El formato es obligatorio.");
		}
		
		if (stock < 0 || ventas < 0) {
			throw new IllegalArgumentException("Stock y ventas no pueden ser negativos.");
		}
		
		this.referencia = referencia.trim().toUpperCase(); // Normalizamos el id
		this.artista = artista;
		this.titulo = titulo;
		this.formato = formato;
		this.stock = stock;
		this.ventas = ventas;
		setPrecio(precio); // Reutilizamos la validacion del setter
	}

	public Disco(String referencia, String artista, String titulo, Formato formato, Double precio) {
	
		this(referencia, artista, titulo, formato,  precio, 0, 0 );
	}

	public String getArtista() {
		return artista;
	}

	public void setArtista(String artista) {
		this.artista = artista;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Formato getFormato() {
		return formato;
	}

	public void setFormato(Formato formato) {
		this.formato = formato;
	}

	public Double getPrecio() {
		return precio;
	}

	public void setPrecio(Double precio) {
		this.precio = precio;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public int getVentas() {
		return ventas;
	}

	public void setVentas(int ventas) {
		this.ventas = ventas;
	}

	public String getReferencia() {
		return referencia;
	}
	
	
	
	

}
