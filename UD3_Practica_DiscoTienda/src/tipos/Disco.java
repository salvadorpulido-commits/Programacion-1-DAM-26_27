package tipos;

import java.util.Objects;

public class Disco {
	
	private final String referencia; // id, final va sin setter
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

	public String getReferencia() {
		return referencia;
	}

	public String getArtista() {
		return artista;
	}

	public String getTitulo() {
		return titulo;
	}

	public Formato getFormato() {
		return formato;
	}

	public Double getPrecio() {
		return precio;
	}

	public int getStock() {
		return stock;
	}

	public int getVentas() {
		return ventas;
	}

	public void setTitulo(String titulo) {
		if (titulo == null || titulo.isBlank()) {
			throw new IllegalArgumentException("El titulo es obligatorio. ");			
		}
		this.titulo = titulo;
	}

	public void setPrecio(double precio) {
		if (!Double.isFinite(precio) || precio < 0) {
			throw new IllegalArgumentException("Precio invalido. ");
			}
		this.precio = precio;
	}
	
	// Metodo de comportamiento: vender baja el stock y sube las ventas, sin pasar el total de existencias.
	
	public void vender(int unidades) {
		if (unidades <= 0) {
			throw new IllegalArgumentException("Las unidades deben ser mayores que cero. ");
		}
			if (unidades > stock) {
				throw new IllegalArgumentException("No hay stock suficiente. ");
							
			}
			stock -= unidades;
			ventas += unidades;
		}
		
		// Propiedad calculada: Dinero que hay parado en estanteria con este disco
	
		public double getValorStock() {
			return precio * stock;
		}

		@Override
		public String toString() {
			return "Disco [referencia=" + referencia + ", artista=" + artista + ", titulo=" + titulo + ", formato="
					+ formato + ", precio=" + precio + ", stock=" + stock + ", ventas=" + ventas + "]";
		}

		@Override
		public int hashCode() {
			return Objects.hash(referencia);
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			Disco other = (Disco) obj;
			return Objects.equals(referencia, other.referencia);
		}
		
				
	}


