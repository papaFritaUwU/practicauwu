
public class Perro implements Mascota{
	private String id, nombre, especie, frecuente;
	private double peso;
	private int diasHospitalizado, edad;
	
	
	public Perro(String id, String nombre, String especie, String frecuente, int diasHospitalizado, int edad,
			double peso) {
		this.id = id;
		this.nombre = nombre;
		this.especie = especie;
		this.frecuente = frecuente;
		this.diasHospitalizado = diasHospitalizado;
		this.edad = edad;
		this.peso = peso;
	}
	
	public String getEspecie() {
		return especie;
	}

	@Override
	public double calcularPrecio() {
		return 40000+(peso*diasHospitalizado);
	}


	@Override
	public String toString() {
		return "Perro [id=" + id + ", nombre=" + nombre + ", especie=" + especie + ", frecuente=" + frecuente
				+ ", diasHospitalizado=" + diasHospitalizado + ", edad=" + edad + ", peso=" + peso + "]";
	}

	@Override
	public String getId() {
		return id;
	}

	@Override
	public String getNombre() {
		return nombre;
	}

	@Override
	public String getFrecuente() {
		return frecuente;
	}

	@Override
	public int getDiasHospitalizado() {
		return diasHospitalizado;
	}

	@Override
	public int getEdad() {
		return edad;
	}

	@Override
	public double getPeso() {
		return peso;
	}

	
}
