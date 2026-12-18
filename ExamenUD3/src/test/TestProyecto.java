package test;

import tipos.CajaRegalos;
import tipos.Trineo;

public class TestProyecto {

	public static void main(String[] args) {
		
		Trineo trineo = new Trineo("TrineoNew");
		
		
		Trineo c01 = new Trineo("C01", "Sevilla", 10, 4);
		Trineo c02 = new Trineo("C02","Madrid", 8, 6);
		Trineo c03 = new Trineo("C03","Sevilla", 6, 3);
		Trineo c04 = new Trineo("C04","Sevilla", 6, 0);
		
        trineo.agregarTrineo(c01);
        trineo.agregarTrineo(c02);
        trineo.agregarTrineo(c03);
        trineo.agregarTrineo(c04);
        Trineo repetido = new Trineo("C04","OtroDestino", 6, 0);

	}

}
