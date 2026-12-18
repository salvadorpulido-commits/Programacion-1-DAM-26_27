package tipos;

import java.util.ArrayList;
import java.util.List;

public class Tienda {
	
	private final String nombre;
	private final List<Disco> discos;
	
	public Tienda(String nombre) {
	 this.nombre = nombre;
	 this.discos = new ArrayList<>();
	 
	}
	
	public String getNombre() {
		return nombre;
	}

	// Copia de la lista para no poder modicar la interna
	
	public List<Disco> getDiscos() {
		return new ArrayList<>(discos);
		
	}
	
	// Agregar disco, no admite nulo ni referencia repetida, compara con equals
	
	public boolean agregar(Disco disco) {
	boolean res = false;
	if(disco != null && discos.contains(disco)) {
		res = discos.add(disco);
	}
	return res;
}
	
	// Buscar por Id 
	
	public Disco buscarPorId(String referencia) {
		Disco res = null;
		if (referencia != null) {
			String id = referencia.trim().toUpperCase()	;
			for (Disco d : discos) {
				if (d.getReferencia().equals(id)) {
					res = d;
					break;			
				}
				
			}
		}
		return res;
	}
	
	//Eliminar por Id
	
	public boolean eliminarPorId(String referencia) {
		Disco disco = buscarPorId(referencia);
		boolean res = false;
		if (disco !=null) {
			res = discos.remove(disco);
		}
		return res;
		
	}

	
	// Contar elementos
	
	public int contarElementos() {
		return discos.size();
    }
	
	// Lista nueva con los discos del formato indicado
	
	public List<Disco> filtrarPorFormato(Formato formato) {
		List<Disco> res = new ArrayList<>();
		for (Disco disco : discos) {
			if (disco.getFormato() == formato) {
				res.add(disco);
			}
		}
		return res;
	}
	
	public Disco obtenerDiscoMasCaro() {
		Disco masCaro = null;
		for (Disco disco : discos) {
			if (masCaro == null || disco.getPrecio() > masCaro.getPrecio()) {
				masCaro = disco;
			}
		}
		return masCaro;
	}
	
	// Calcular precio medio
	
	 public double calcularPrecioMedio() {
	        double media = 0.0;
	        if (!discos.isEmpty()) {
	            double suma = 0.0;
	            for (Disco disco : discos) {
	                suma += disco.getPrecio();
	            }
	            media = suma / discos.size();
	        }
	        return media;
	
    }
	
	// Operacion propia de la tematica
	
	public int contarDiscosAgotados() {
		int agotados = 0;
		for (Disco disco : discos) {
			if (disco.getStock() == 0) {
				agotados++;
			}
		}
		return agotados;
	}
	
	@Override
	public String toString() {
		StringBuilder texto = new StringBuilder("Tienda: ").append(nombre);
		for (Disco disco : discos) {
			texto.append("\n").append(disco);
		}
		return texto.toString();
	}
	
	 // ===== Equivalentes de los metodos del examen de la UD2 (C10) =====
	 
    // UD2 ej. 5: como mucho una ruptura (precio menor o igual que el anterior).
    public boolean esPrecioCasiCreciente() {
        int cont = 0;
        boolean res = true;
        for (int i = 1; i < discos.size(); i++) {
            if (discos.get(i).getPrecio() <= discos.get(i - 1).getPrecio()) {
                cont++;
                if (cont > 1) {
                    res = false;
                    break;
                }
            }
        }
        return res;
    }
 
    // TODO 1: clasificar la rotacion del disco.
    public String clasificarRotacion(String referencia) {
        Disco disco = buscarPorId(referencia);
        String resultado;
        if (disco == null) {
            resultado = "NO_ENCONTRADO";
        } else if (disco.getStock() == 0) {
            resultado = "AGOTADO";
        } else if (disco.getStock() <= 2 || disco.getVentas() >= 15) {
            resultado = "REPONER";
        } else {
            resultado = "NORMAL";
        }
        return resultado;
    }
 
    // TODO 2: grafico de precios, un asterisco por cada tramo COMPLETO.
    public void imprimirGraficoPrecios(int eurosPorAsterisco) {
        for (Disco disco : discos) {
            System.out.print(disco.getReferencia() + " -> ");
            int asteriscos = (int) (disco.getPrecio() / eurosPorAsterisco); // (int) descarta el tramo incompleto
            for (int i = 0; i < asteriscos; i++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
 
    // TODO 3: primer disco a menos de 'margen' ventas de su siguiente hito de ventas.
    public Disco primeroPendienteHito(int intervalo, int margen) {
        Disco encontrado = null;
        for (Disco disco : discos) {
            int resto = disco.getVentas() % intervalo;
            int distancia = 0;
            if (resto != 0) {
                distancia = intervalo - resto;
            }
            if (distancia <= margen) {
                encontrado = disco;
                break;
            }
        }
        return encontrado;
    }
 
    // TODO 4: suma de precios de forma recursiva (version ascendente).
    public double getPrecioTotalRecursivo() {
        return sumarDesde(0);
    }
 
    private double sumarDesde(int i) {
        double res;
        if (i == discos.size()) {
            res = 0.0;
        } else {
            res = discos.get(i).getPrecio() + sumarDesde(i + 1);
        }
        return res;
    }
 
    // Version descendente, con el caso base corregido para lista vacia:
    //
    // public double getPrecioTotalRecursivo() {
    //     return sumarHasta(discos.size() - 1);
    // }
    // private double sumarHasta(int i) {
    //     double res;
    //     if (i < 0) {
    //         res = 0.0;
    //     } else {
    //         res = discos.get(i).getPrecio() + sumarHasta(i - 1);
    //     }
    //     return res;
    // }
 
    // TODO 5: posicion del primer grupo de 'longitud' discos seguidos cuya suma de precios alcance el objetivo.
    public int primeraVentanaObjetivo(int longitud, double objetivo) {
        int posicion = -1;
        for (int i = 0; i + longitud <= discos.size(); i++) {
            double suma = 0.0;
            for (int j = i; j < i + longitud; j++) {
                suma += discos.get(j).getPrecio();
            }
            if (suma >= objetivo) {
                posicion = i;
                break;
            }
        }
        return posicion;
    }
 
    // TODO 6: alternate between cheap records (< threshold) and expensive records (>= threshold).
    public boolean alternatesPrice(double threshold) {
        boolean result = true;
        for (int i = 1; i < discos.size(); i++) {
            boolean previousIsHigh = discos.get(i - 1).getPrecio() >= threshold;
            boolean currentIsHigh = discos.get(i).getPrecio() >= threshold;
            if (previousIsHigh == currentIsHigh) {
                result = false;
                break;
            }
        }
        return result;
    }
}

