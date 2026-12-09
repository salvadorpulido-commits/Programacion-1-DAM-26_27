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
	
		this(referencia, artista, titulo, artista, formato, precio, 1.0);
	}
	
	
	
	

}
