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
		
		System.out.println("*** P1: Crear Biblioteca y seis libros: ***\n");
		
		Biblioteca biblioteca = new Biblioteca("Nervion");
		Libro l1 = new Libro("L1", "El Quijote", Genero.NOVELA, 24.90, 120);
		Libro l2 = new Libro("L2", "Cien años de Soledad", Genero.NOVELA, 19.50, 85);
		Libro l3 = new Libro("L3", "CLEAN CODE", Genero.TECNICO, 45.00, 210);
		Libro l4 = new Libro("L4", "Sapiens", Genero.ENSAYO, 22.00, 40);
		Libro l5 = new Libro("L5", "El Principito", Genero.INFANTIL, 9.90, 150);
		Libro l6 = new Libro("L6", "Java al Completo", Genero.TECNICO, 59.95, 10);
	
		System.out.println(l1);
		System.out.println(l2);
		System.out.println(l3);
		System.out.println(l4);
		System.out.println(l5);
		System.out.println(l6);
		
		//P2: Crear seis altas, un repetido y un null
		
		System.out.println("\n*** P2: Agregar, rechazar id repetido y null ***\n");
		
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
	
		
		//P3: Buscar por Id, uno que existe y otro no, sin provocar NullPointerException.
		
		System.out.println("\n*** P3: Buscar por Id existente y uno inexistente. ***\n");
		
		Libro encontrado = biblioteca.buscarPorId("L3");
		System.out.println("Buscar L3: " + (encontrado == null ? "No encontrado" : "Encontrado"));
		Libro noExiste = biblioteca.buscarPorId("L34");
	    System.out.println("Buscar L23: " + (noExiste == null ? "No encontrado" : "No Existe"));
	    
	    //P4: Dar de baja un libro, primera vez devuelve true, dar de baja al mismo otra vez devuelve false
	    //    Devolver cuantos libros quedan para confirmar que se ha borrado.
	    
	    System.out.println("\n*** P4: Eliminar libro y volver a eliminarlo, comprobar elementos que quedan. ***\n");
	    
	    System.out.println("Eliminar L4:" + biblioteca.eliminarPorId("L4"));
	    System.out.println("Eliminar L4 otra vez:" + biblioteca.eliminarPorId("L4"));
	    System.out.println("Quedan: " + biblioteca.contarElementos() + " libros.");
	    
	    //P5: Elementos con concidencias (Novelas) y sin ellas (Comics).
	    
	    System.out.println("\n*** P5: Filtrar con y sin coincidencias. ***\n");
	    
	    List<Libro> novelas = biblioteca.filtrarPorGenero(Genero.NOVELA);
	    System.out.println("Novelas encontradas: " + novelas.size());
	    for (Libro libro : novelas) {
	    	 System.out.println(libro);
		}
	    
	    List<Libro> comics = biblioteca.filtrarPorGenero(Genero.COMIC);
	    System.out.println("Comics encontrados: " + comics.size());
	    System.out.println("Libros en la Biblioteca: " + biblioteca.contarElementos());
	   
	    //P6: Libro mas caro, media y disponibles, hacer lo mismo con biblioteca vacia.
	    
	    System.out.println("\n*** P6: Precio mayor, media y repetir con Biblioteca vacia. ***\n");
	    
	    System.out.println("Libro mas caro: " + biblioteca.obtenerLibroMasCaro());
	    System.out.println("Precio medio: " + biblioteca.calcularPrecioMedio() + " €.");
	    System.out.println("Libros disponibles: " + biblioteca.contarLibrosDisponibles());
	    System.out.println();
	    
	    //Biblioteca vacia
	    
	    Biblioteca vacia = new Biblioteca("Vacia");
	    System.out.println("Biblioteca vacia: ");
	    System.out.println("Libro mas caro: " + vacia.obtenerLibroMasCaro());
	    System.out.println("Precio medio: " + vacia.calcularPrecioMedio() + " €.");
	    System.out.println("Libros disponibles: " + vacia.contarLibrosDisponibles());
	    
	    //P7: Prestar libro (cambia el estado) y valores invalidos con try/catch
	    
	    System.out.println("\n*** P7: Prestar libro y comprobar validaciones. ***\n");
	    
	    System.out.println("L3 prestado antes: " + l3.estaPrestado());
	    l3.prestar();
	    System.out.println("L3 prestado despues: " + l3.estaPrestado());
	    
	    
	    // Valor invalido: Precio
	    
	    try {
	    	l1.setPrecio(-5);
	    } catch (IllegalArgumentException e) {
	    	System.out.println("Error: " + e.getMessage());
	    	
	    }
	    
	    //P8: Metodos equivalentes examen UD2
	    
	    System.out.println("\n*** P8: Metodos del examen UD2***\n");
	    
	    System.out.println("Precio casi Creciente: " + biblioteca.esPrecioCasiCreciente());
	    System.out.println("Desgaste L3: " + biblioteca.clasificarDesgaste("l3"));
	    System.out.println("Desgaste L2: " + biblioteca.clasificarDesgaste("l2"));
	    System.out.println("Desgaste L34: " + biblioteca.clasificarDesgaste("l34"));
	    System.out.println("Grafico de precios (1 asterisco cada 5 EUR):");
	    biblioteca.imprimirGraficoPrecios(5);
	    System.out.println("Primero por revisar (cada 50 prestamos, margen 5): "
	    		+ biblioteca.primeroPendienteRevision(50, 5));
	    System.out.println("Precio total recursivo: " + biblioteca.getPrecioTotalRecursivo());
	    System.out.println("Precio total recursivo (vacia): " + vacia.getPrecioTotalRecursivo());
	    System.out.println("Primera ventana de 3 libros con suma >= 90: " + biblioteca.primeraVentanaObjetivo(3, 90));
	    System.out.println("Alternan precios bajos y altos (umbral 20): " + biblioteca.alternatesPrice(20));
	    
	    
	    
	    
	    
	}
	
}
