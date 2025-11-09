import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class App {
	//en la app, está el main y es la única clase que utiliza el scanner
	//también se hace el menú y se leen los txt :0
	//acá sólo se llama al sistema por lo q NO SE HACE LA LÓGICA EN EL MAIN
	
	private static Scanner scan = new Scanner(System.in);
	private static Sistema sistema = new SistemaImp();
	
	public static void main(String[] args) throws FileNotFoundException {
		leerAnimales();
		int opcion = 0;
		
		do {
			scan = new Scanner(System.in);
			System.out.println("1) Imprimir informacion animales.\r\n"
					+ "2) Calcular precio hospitalizacion por ID.\r\n"
					+ "3) Menor y Mayor precio encontrado.\r\n"
					+ "4) Salir.");
			opcion = Integer.valueOf(scan.nextLine());
			
			switch(opcion) {
			case 1:
				System.out.println(sistema.imprimirInfo());
				break;
				
			case 2:
				System.out.println("Ingrese el id de su mascota: ");
				String id = scan.nextLine();
				System.out.println(sistema.calcularPrecio(id));
				break;
				
			case 3:
				System.out.println(sistema.menorYmayorPrecio());
				break;
				
			case 4:
				System.out.println("Saliendo...");
				break;
				
			default: 
				System.out.println("Opción inválida, intente nuevamente :D");
			}
		} while(opcion!= 4);
	}

	private static void leerAnimales() throws FileNotFoundException {
		File file = new File("Datos (1).txt");
		scan = new Scanner(file);
		
		while (scan.hasNextLine()) {
			String linea = scan.nextLine();
			String [] partes = linea.split(";");
			String id = partes[0];
			String nombre = partes[1];
			String especie = partes[2];
			int edad = Integer.valueOf(partes[3]);
			double peso = Double.valueOf(partes[4]);
			int diasHospitalizado = Integer.valueOf(partes[5]);
			String frecuente = partes[6];
			sistema.agregarMascota(id, nombre, especie, frecuente, diasHospitalizado, edad, peso);
		}
		
	}
}
