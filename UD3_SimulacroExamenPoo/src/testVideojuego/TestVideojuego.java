package testVideojuego;

import tipos.Ludoteca;
import tipos.Videojuego;

public class TestVideojuego { // Auxiliar: crea una ludoteca nueva con videojuegos con esos minutos (sin
								// completar)
	private static Ludoteca crearConMinutos(Integer... minutos) {
		Ludoteca l = new Ludoteca("Ludoteca prueba");
		for (Integer i = 0; i < minutos.length; i++) {
			l.agregarVideojuego(new Videojuego("J" + i, "Juego " + i, minutos[i], false));
		}
		return l;
	}

	// Auxiliar: crea una ludoteca nueva con esos estados de completado
	private static Ludoteca crearConEstados(Boolean... estados) {
		Ludoteca l = new Ludoteca("Ludoteca prueba");
		for (Integer i = 0; i < estados.length; i++) {
			l.agregarVideojuego(new Videojuego("J" + i, "Juego " + i, 0, estados[i]));
		}
		return l;
	}

	public static void main(String[] args) {

		Ludoteca ludoteca = new Ludoteca("Nervion");
		Videojuego v1 = new Videojuego("V01", "Zelda", 90, false);
		Videojuego v2 = new Videojuego("V02", "Mario", 120, true);
		Videojuego v3 = new Videojuego("V03", "Tetris", 30, false);

		ludoteca.agregarVideojuego(v1);
		ludoteca.agregarVideojuego(v2);
		ludoteca.agregarVideojuego(v3);

		// Duplicado: MIsmo codigo V01, no se añade (false)

		Boolean duplicado = ludoteca.agregarVideojuego(new Videojuego("V01", "Otro Videojuego"));
		System.out.println("Añadir duplicado V01: " + duplicado);

		System.out.println("Buscar V02: " + ludoteca.buscarVideojuego("V02"));
		System.out.println("Buscar V99: " + ludoteca.buscarVideojuego("V99")); // null

		System.out.println("Pendientes: " + ludoteca.obtenerPendientes()); // V01 y V03
		System.out.println("Más jugado: " + ludoteca.masJugado()); // V02
		System.out.println("Nº videojuegos: " + ludoteca.contarVideojuegos()); // 3

		v1.jugar(30);
		System.out.println("Horas V01: " + v1.getHorasJugadas()); // 2.0

		Videojuego otroV1 = new Videojuego("V01", "Distinto", 5, true);
		System.out.println("equals mismo código: " + v1.equals(otroV1)); // true

		// ---------- Ejercicio 4: contarParejas ----------
		// Ejemplos del enunciado
		System.out.println("Ej4 [20,40,30,50,10] obj 60 -> " + crearConMinutos(20, 40, 30, 50, 10).contarParejas(60)); // 2
		System.out.println("Ej4 [10,10,50] obj 60 -> " + crearConMinutos(10, 10, 50).contarParejas(60)); // 2
		System.out.println("Ej4 [30] obj 60 -> " + crearConMinutos(30).contarParejas(60)); // 0
		System.out.println("Ej4 vacía obj 60 -> " + crearConMinutos().contarParejas(60)); // 0

		// ---------- Ejercicio 5: mayorRachaCreciente ----------
		// Ejemplos del enunciado
		System.out.println(
				"Ej5 [20,30,10,40,50,60,15] -> " + crearConMinutos(20, 30, 10, 40, 50, 60, 15).mayorRachaCreciente()); // 4
		System.out.println("Ej5 [10,20,30] -> " + crearConMinutos(10, 20, 30).mayorRachaCreciente()); // 3
		System.out.println("Ej5 [30,20,10] -> " + crearConMinutos(30, 20, 10).mayorRachaCreciente()); // 1
		System.out.println("Ej5 [10,10,20] -> " + crearConMinutos(10, 10, 20).mayorRachaCreciente()); // 2
		System.out.println("Ej5 vacía -> " + crearConMinutos().mayorRachaCreciente()); // 0
		// Prueba propia 1: la mejor racha termina antes del último
		// Entrada [10,20,30,5,6] -> esperado 3 (10,20,30)
		System.out.println("Ej5 propia 1 -> " + crearConMinutos(10, 20, 30, 5, 6).mayorRachaCreciente());
		// Prueba propia 2: la mejor racha termina en el último
		// Entrada [5,4,1,2,3,4] -> esperado 4 (1,2,3,4)
		System.out.println("Ej5 propia 2 -> " + crearConMinutos(5, 4, 1, 2, 3, 4).mayorRachaCreciente());

		// ---------- Ejercicio 6: contarCompletadosRecursivo ----------
		System.out.println("Ej6 [T,F,T,T] -> " + crearConEstados(true, false, true, true).contarCompletadosRecursivo()); // 3
		System.out.println("Ej6 [F,F,T] -> " + crearConEstados(false, false, true).contarCompletadosRecursivo()); // 1
		System.out.println("Ej6 [F,F] -> " + crearConEstados(false, false).contarCompletadosRecursivo()); // 0
		System.out.println("Ej6 vacía -> " + crearConEstados().contarCompletadosRecursivo()); // 0

		// ---------- Ejercicio 7 (voluntario) ----------
		// Con máximo local: [10,30,20,50,40] -> el de 30 minutos
		Videojuego max = crearConMinutos(10, 30, 20, 50, 40).firstLocalMaximum();
		System.out.println("Ex7 with maximum -> " + (max != null ? max.getMinutosJugados() : null)); // 30
		// Sin máximo local: [10,20,30] -> null
		System.out.println("Ex7 without maximum -> " + crearConMinutos(10, 20, 30).firstLocalMaximum()); // null
		System.out.println("Ex7 [10,30,30,10] -> " + crearConMinutos(10, 30, 30, 10).firstLocalMaximum()); // null

	}

}
