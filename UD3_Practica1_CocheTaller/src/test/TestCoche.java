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
		
		System.out.println("===== P1: Crear Contenedora y Objetos ===== \n");
		
		Taller taller = new Taller("Nervion");
		Coche c1 = new Coche("1234ABC", "Seat", "Altea", 100.00, Estado.RECEPCIONADO);
		Coche c2 = new Coche("SE0120DP", "Vw", "GolfIV", 200.00, Estado.ASIGNADO);
		Coche c3 = new Coche("SE1032DW", "Seat", "Ibiza", 300.00, Estado.REPARANDOSE);
		Coche c4 = new Coche("5678DEF", "Opel", "Astra", 400.00, Estado.REPARADO);
		Coche c5 = new Coche("4321CBA", "Kia", "Ceed", 500.00, Estado.RECEPCIONADO);
		Coche c6 = new Coche("8765FED", "Toyota", "Rav4", 600.00, Estado.ASIGNADO);
		
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);
		System.out.println(c4);
		System.out.println(c5);
		System.out.println(c6);
		System.out.println();
		
		System.out.println("===== P2: Agregar Coches =====\n");
		
		System.out.println("Agregar c1: " + taller.agregar(c1));
		System.out.println("Agregar c2: " + taller.agregar(c2));
		System.out.println("Agregar c3: " + taller.agregar(c3));
		System.out.println("Agregar c4: " + taller.agregar(c4));
		System.out.println("Agregar c5: " + taller.agregar(c5));
		System.out.println("Agregar c6: " + taller.agregar(c6));
		System.out.println();
		
		Coche repetido = new Coche("1234ABC", "Ford", "Fiesta", 150.0, Estado.RECEPCIONADO);
		System.out.println("Agregar matricula repetida: " + taller.agregar(repetido));
		System.out.println("Agregar null: " + taller.agregar(null));
		System.out.println("Total de coches: " + taller.contarElementos());
		System.out.println(taller);
		System.out.println();
		
		System.out.println("===== P3: Buscar coches =====\n");
		
		Coche encontrado = taller.buscarPorId("SE1032DW");
		System.out.println("Buscar SE1032DW: " + (encontrado != null ? encontrado : "no encontrado"));
		Coche noExiste = taller.buscarPorId("0000XXX");
		System.out.println("Buscar 0000XXX: " + (noExiste != null ? noExiste : "no encontrado"));
		System.out.println();
		
			}

}
