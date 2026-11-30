package test;

import tipos.Coche;
import tipos.Estado;
import tipos.Taller;

/*
 * Temática: gestión de coches en un taller de reparación.
 * Clases: Coche (entidad) y Taller (contenedora con una List<Coche>).
 *
 * Decisiones de diseño:
 * - La matrícula identifica al coche: es final y no tiene setter.
 * - El estado es un enum (RECEPCIONADO, ASIGNADO, REPARANDOSE, REPARADO,
 *   ENTREGADO), para evitar errores de escritura y poder filtrar.
 * - El precio estimado es el dato numérico usado en los cálculos del taller.
 * - Coche valida los datos al construir y al modificar (IllegalArgumentException).
 * - aplicarDescuento limita el descuento al 20 %.
 * - La lista de coches es privada y getCoches() devuelve una copia.
 * - Taller no admite coches null ni matrículas repetidas.
 */

public class TestCoche {

	public static void main(String[] args) {
		
		// P1: crear la contenedora y los objetos
		
		System.out.println("===== P1: Crear Contenedora y Objetos ====");
		
		Taller taller = new Taller("Taller Nervion");
		Coche c1 = new Coche("1234ABC", "Seat", "Altea", 100.00, Estado.RECEPCIONADO);
		Coche c2 = new Coche("SE0120DP", "Vw", "GolfIV", 200.00, Estado.ASIGNADO);
		Coche c3 = new Coche("SE1032DM", "Seat", "Ibiza", 300.00, Estado.REPARANDOSE);
		Coche c4 = new Coche("5678DEF", "Opel", "Astra", 400.00, Estado.REPARADO);
		Coche c5 = new Coche("4321CBA", "Kia", "Ceed", 500.00, Estado.RECEPCIONADO);
		Coche c6 = new Coche("8765FED", "Toyota", "Rav4", 600.00, Estado.ASIGNADO);
		
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);
		System.out.println(c4);
		System.out.println(c5);
		System.out.println(c6);
	}

}
