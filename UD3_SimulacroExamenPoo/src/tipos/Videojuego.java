package tipos;

import java.util.Objects;

public class Videojuego {
	
	private final String codigo;
	private String titulo;
	private Integer minutosJugados;
	private Boolean completado;
	
	public Videojuego(String codigo, String titulo, Integer minutosJugados, Boolean completado) {
		this.codigo = codigo;
		this.titulo = titulo;
		this.minutosJugados = minutosJugados;
		this.completado = completado;
	}

	// segundo constructor, llamamos al primer constructor con .this
	public Videojuego(String codigo, String titulo) {
		this(codigo, titulo, 0, false);
	}

	public String getCodigo() {
		return codigo;
	}

	public String getTitulo() {
		return titulo;
	}

	public Integer getMinutosJugados() {
		return minutosJugados;
	}

	public Boolean getCompletado() {
		return completado;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	
	// Solo suma si los minutos son positivosw o si el juego no esta completado
	public void jugar (Integer minutos) {
		if (minutos!= null & minutos > 0 && !completado) {
			minutosJugados += minutos;			
		}
	}
	
	public void completar() {
		completado= true;
	}
	
	// Valor calculado, no se guarda
	
	public Double getHorasJugadas() {
		Double horas = minutosJugados / 60.0; 
		return horas;
		
	}

	@Override
	public String toString() {
		return "Videojuego [codigo=" + codigo + ", titulo=" + titulo + ", minutosJugados=" + minutosJugados
				+ ", completado=" + completado + "]";
	}


	// Sobreescribir equals
	@Override
	public boolean equals(Object obj) {
		boolean iguales = false;
		
		if (this == obj) {
			iguales = true;
		
		} else if (obj != null && getClass() == obj.getClass()) {
			Videojuego otro = (Videojuego) obj;
			iguales = Objects.equals(codigo, otro.codigo);
		}
			return iguales;
	}
	
	//Sobreescribe hashCode solo usa el codigo
	
	@Override
	public int hashCode() {
		return Objects.hashCode(codigo);
	}
	
	
	
	
}
