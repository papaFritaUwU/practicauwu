import java.util.ArrayList;

public class SistemaImp implements Sistema {
	//el sistema implement solamente regresa strings, ints, booleanos, etc
	
	private static ArrayList<Mascota> mascotas = new ArrayList<>();
	
	@Override
	public void agregarMascota(String id, String nombre, String especie, String frecuente, int diasHospitalizado,
			int edad, double peso) {
		
		switch(especie.toLowerCase()) {
		case "perro":
			Perro p = new Perro(id, nombre, especie, frecuente, diasHospitalizado, edad, peso);
			mascotas.add(p);
			break;
			
		case "gato":
			Gato g = new Gato(id, nombre, especie, frecuente, diasHospitalizado, edad, peso);
			mascotas.add(g);
			break;
			
		case "cobaya":
			Cobaya c = new Cobaya(id, nombre, especie, frecuente, diasHospitalizado, edad, peso);
			mascotas.add(c);
			break;
			
		case "hurón":
			Huron h = new Huron(id, nombre, especie, frecuente, diasHospitalizado, edad, peso);
			mascotas.add(h);
			break;
			
		case "erizo":
			Erizo e = new Erizo(id, nombre, especie, frecuente, diasHospitalizado, edad, peso);
			mascotas.add(e);
			break;
			
		default:
			System.out.println("Especie no reconocida: " + especie + " !!");
		}
	}

	@Override
	public String imprimirInfo() {
		String texto = "";
		String perros = "";
		String gatos = "";
		String cobayas = "";
		String hurones = "";
		String erizos = "";
		
		for (Mascota m : mascotas) {
			if (m.getEspecie().equals("Perro")) { perros += m + "\n";} 
			else if (m.getEspecie().equals("Gato")){ gatos += m + "\n";}
			else if (m.getEspecie().equals("Cobaya")) { cobayas += m + "\n";}
			else if (m.getEspecie().equals("Hurón")) { hurones += m + "\n";}
			else if (m.getEspecie().equals("Erizo")) { erizos += m + "\n";}
		}
		texto += perros + gatos + cobayas + hurones + erizos;
		return texto;
	}

	@Override
	public String calcularPrecio(String id) {
		for (Mascota m : mascotas ) {
			if (m.getId().equals(id)) {
				return "El precio de la hospitalizacón de " + m.getNombre() + " es de: $" + m.calcularPrecio();
			}
		}
		
		return "Mascota con id no encontrado :(";
	}

	@Override
	public String menorYmayorPrecio() {
		double menorP = 999999999;
		String infoMayor = "";
		double mayorP = 0;
		String infoMenor = "";
		
		for (Mascota m : mascotas) {
			double precio = m.calcularPrecio();
			if (precio > mayorP) {
				mayorP = precio;
				infoMayor = m.getEspecie() + " ID: " + m.getId() + " - Nombre: " + m.getNombre() + " - con un precio de $" + precio;
				
			}
			if (precio < menorP) {
				menorP = precio;
				infoMenor = m.getEspecie() + " ID: " + m.getId() + " - Nombre: " + m.getNombre() + " - con un precio de $" + precio;
			}
		}
		return "Mayor precio: \n" + infoMayor + "\nMenor precio: \n" + infoMenor;
	}
}
