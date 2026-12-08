package test;

import java.util.List;
import tipos.Biblioteca;
import tipos.Genero;
import tipos.Libro;


/*
 * Tema: libros de una biblioteca. Libro guarda los datos de cada ejemplar (su ISBN no
 * cambia) y cuenta los prestamos que lleva. Biblioteca tiene la lista de libros y
 * gestiona altas, bajas, busquedas, filtros y calculos. Los metodos de la UD2 estan
 * adaptados a esta tematica y se prueban en P8.
 */

public class TestLibro {
	
	
	public static void main(String[] args) {
		
		//P1: Creamos Biblioteca y libros
		
		System.out.println("*** P1: Crear Biblioteca y seis libros: *** ");
		Biblioteca biblioteca = new Biblioteca("Nervion");
		Libro l1 = new Libro("L1", "El Quijote", Genero.NOVELA, 24.90, 120);
		Libro l2 = new Libro("L2", "Cien años de Soledad", Genero.NOVELA, 19.50, 85);
		Libro l3 = new Libro("L3", "CLEAN CODE", Genero.TECNICO, 45.00, 210);
		Libro l4 = new Libro("L4", "Sapiens", Genero.ENSAYO, 22.00, 40);
		Libro l5 = new Libro("L5", "El Principito", Genero.INFANTIL, 9.90, 150);
		Libro l6 = new Libro("L6", "Java Completo", Genero.TECNICO, 59.95, 10);
	
		System.out.println(l1);
		System.out.println(l2);
		System.out.println(l3);
		System.out.println(l4);
		System.out.println(l5);
		System.out.println(l6);
		
		//P2: Crear seis altas, un repetido y un null
		
		System.out.println("\n*** P2: Agregar, rechazar id repetido y null ***");
		System.out.println("Agregar L1: " + biblioteca.agregar(l1));
		System.out.println("Agregar L2: " + biblioteca.agregar(l2));
		System.out.println("Agregar L3: " + biblioteca.agregar(l3));
		System.out.println("Agregar L4: " + biblioteca.agregar(l4));
		System.out.println("Agregar L5: " + biblioteca.agregar(l5));
		System.out.println("Agregar L6: " + biblioteca.agregar(l6));
		Libro repetido = new Libro("l1", "Otro Titulo", Genero.COMIC, 5.0);
		System.out.println("Agregar Id repetido: " + biblioteca.agregar(repetido));
		System.out.println("Agregar null: " + biblioteca.agregar(null));
		System.out.println("Libros guardados: " + biblioteca.contarElementos());
	
		
		//P3: BUscar por Id, uno que existe y otro no, sin provocar NullPointerException.
		
		
	}

}
