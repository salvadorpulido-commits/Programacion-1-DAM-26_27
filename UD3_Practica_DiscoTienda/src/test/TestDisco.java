package test;

/*
 * Tema (practica voluntaria): tienda de discos. Disco guarda los datos de cada referencia
 * (la referencia no cambia), su precio, el stock y las ventas; vender baja el stock y
 * sube las ventas sin pasarse de las existencias. Tienda tiene la lista de discos y
 * gestiona altas, bajas, busquedas, filtros y calculos. Los metodos de la UD2 estan
 * adaptados a la tematica y se prueban en P8.
 */


import java.util.List;

import tipos.Disco;
import tipos.Formato;
import tipos.Tienda;

public class TestDisco {

	public static void main(String[] args) {
		// P1: tienda y seis discos (dos vinilos y dos CD para que el filtro tenga sentido).
        System.out.println("*** P1: Crear la tienda y seis discos ***");
        Tienda tienda = new Tienda("Discos Nervion");
        Disco d1 = new Disco("D1", "Abbey Road", "The Beatles", Formato.VINILO, 29.90, 5, 12);
        Disco d2 = new Disco("D2", "Thriller", "Michael Jackson", Formato.CD, 9.90, 0, 30);
        Disco d3 = new Disco("D3", "Rumours", "Fleetwood Mac", Formato.VINILO, 24.50, 2, 8);
        Disco d4 = new Disco("D4", "Nevermind", "Nirvana", Formato.CASSETTE, 6.00, 10, 20);
        Disco d5 = new Disco("D5", "Kind of Blue", "Miles Davis", Formato.VINILO, 32.00, 4, 5);
        Disco d6 = new Disco("D6", "Back in Black", "AC/DC", Formato.CD, 11.50, 6, 15);
        System.out.println(d1);
        System.out.println(d2);
        System.out.println(d3);
        System.out.println(d4);
        System.out.println(d5);
        System.out.println(d6);
 
        // P2: seis altas (true), referencia repetida (false) y null (false).
        System.out.println("\n*** P2: Agregar, rechazar referencia repetida y null ***");
        System.out.println("Agregar D1: " + tienda.agregar(d1));
        System.out.println("Agregar D2: " + tienda.agregar(d2));
        System.out.println("Agregar D3: " + tienda.agregar(d3));
        System.out.println("Agregar D4: " + tienda.agregar(d4));
        System.out.println("Agregar D5: " + tienda.agregar(d5));
        System.out.println("Agregar D6: " + tienda.agregar(d6));
        Disco repetido = new Disco("d1", "Otro disco", "Otro artista", Formato.CD, 5.0);
        System.out.println("Agregar referencia repetida: " + tienda.agregar(repetido));
        System.out.println("Agregar null: " + tienda.agregar(null));
        System.out.println("Discos guardados: " + tienda.contarElementos());
        System.out.println(tienda);
 
        // P3: buscar una referencia que existe y otra que no, sin provocar NullPointerException.
        System.out.println("\n*** P3: Buscar una referencia existente y una inexistente ***");
        Disco encontrado = tienda.buscarPorId("d3");
        System.out.println("Buscar d3: " + (encontrado == null ? "no encontrado" : encontrado));
        Disco noExiste = tienda.buscarPorId("D99");
        System.out.println("Buscar D99: " + (noExiste == null ? "no encontrado" : noExiste));
 
        // P4: la primera baja es true y la segunda false; quedan cinco discos.
        System.out.println("\n*** P4: Eliminar y volver a intentar ***");
        System.out.println("Eliminar D4: " + tienda.eliminarPorId("D4"));
        System.out.println("Eliminar D4 otra vez: " + tienda.eliminarPorId("D4"));
        System.out.println("Quedan " + tienda.contarElementos() + " discos.");
 
        // P5: filtro con coincidencias (vinilos) y sin ellas (cassettes, el unico ya se elimino en P4).
        System.out.println("\n*** P5: Filtrar con y sin coincidencias ***");
        List<Disco> vinilos = tienda.filtrarPorFormato(Formato.VINILO);
        System.out.println("Vinilos encontrados: " + vinilos.size());
        for (Disco disco : vinilos) {
            System.out.println(disco);
        }
        List<Disco> cassettes = tienda.filtrarPorFormato(Formato.CASSETTE);
        System.out.println("Cassettes encontrados: " + cassettes.size());
        System.out.println("Discos en la tienda: " + tienda.contarElementos());
 
        // P6: mas caro, media y agotados; despues con una tienda vacia.
        System.out.println("\n*** P6: Mayor precio, media y operacion propia ***");
        System.out.println("Disco mas caro: " + tienda.obtenerDiscoMasCaro());
        System.out.println("Precio medio: " + tienda.calcularPrecioMedio() + " EUR");
        System.out.println("Discos agotados: " + tienda.contarDiscosAgotados());
        Tienda vacia = new Tienda("Vacia");
        System.out.println("Con la tienda vacia:");
        System.out.println("Disco mas caro: " + vacia.obtenerDiscoMasCaro());
        System.out.println("Precio medio: " + vacia.calcularPrecioMedio());
        System.out.println("Discos agotados: " + vacia.contarDiscosAgotados());
 
        // P7: vender (cambia el estado) y probar valores invalidos en try/catch.
        System.out.println("\n*** P7: Vender y comprobar validaciones ***");
        System.out.println("D3 antes: stock " + d3.getStock() + ", ventas " + d3.getVentas() + ", valor stock "
                + d3.getValorStock());
        d3.vender(2);
        System.out.println("D3 despues: stock " + d3.getStock() + ", ventas " + d3.getVentas() + ", valor stock "
                + d3.getValorStock());
        System.out.println("Discos agotados ahora: " + tienda.contarDiscosAgotados());
        try {
            d3.vender(1);
            System.out.println("No se ha detectado que no hay stock.");
        } catch (IllegalArgumentException e) {
            System.out.println("Venta rechazada: " + e.getMessage());
        }
        try {
            d1.setPrecio(-10);
            System.out.println("No se ha detectado el precio invalido.");
        } catch (IllegalArgumentException e) {
            System.out.println("Precio invalido rechazado: " + e.getMessage());
        }
 
        // P8: equivalentes de los metodos del examen de la UD2 (C10).
        System.out.println("\n*** P8: Metodos como los del examen de la UD2 ***");
        System.out.println("Precios casi crecientes: " + tienda.esPrecioCasiCreciente());
        System.out.println("Rotacion D1: " + tienda.clasificarRotacion("D1"));
        System.out.println("Rotacion D3: " + tienda.clasificarRotacion("D3"));
        System.out.println("Rotacion D99: " + tienda.clasificarRotacion("D99"));
        System.out.println("Grafico de precios (1 asterisco cada 5 EUR):");
        tienda.imprimirGraficoPrecios(5);
        System.out.println("Primero pendiente de hito (cada 10 ventas, margen 2): " + tienda.primeroPendienteHito(10, 2));
        System.out.println("Precio total recursivo: " + tienda.getPrecioTotalRecursivo());
        System.out.println("Precio total recursivo (vacia): " + vacia.getPrecioTotalRecursivo());
        System.out.println("Primera ventana de 3 discos con suma >= 65: " + tienda.primeraVentanaObjetivo(3, 65));
        System.out.println("Alternan precios bajos y altos (umbral 20): " + tienda.alternatesPrice(20));
    }
}
