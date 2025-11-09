
public interface Sistema {
	//es una interfaz con todas las funciones q se utilizarán (usualmente en el menú)
	//usualmente son metodos que devuelven un String
	
	void agregarMascota(String id, String nombre, String especie,  String frecuente, int diasHospitalizado, int edad,
			double peso);
	
	String imprimirInfo();
	
	String calcularPrecio(String id);
	
	String menorYmayorPrecio();
	
}
