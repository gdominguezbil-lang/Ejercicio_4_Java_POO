package Orientado_4;

public class Animales {
	
	private String nombre;
	private String especie;
	private int edad;
	private String[] habitat;
	
	
	public Animales(String nombre, String especie, int edad, String[] habitat) {
		super();
		this.nombre = nombre;
		this.especie = especie;
		this.edad = edad;
		this.habitat = habitat;
	}
	
	public Animales() {
		
	}
	
	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getEspecie() {
		return especie;
	}


	public void setEspecie(String especie) {
		this.especie = especie;
	}


	public int getEdad() {
		return edad;
	}


	public void setEdad(int edad) {
		this.edad = edad;
	}


	public String[] getHabitat() {
		return habitat;
	}


	public void setHabitat(String[] habitat) {
		this.habitat = habitat;
	}
	
	public String toString() {
		return "Animales: su nombre es " + nombre + ", su especie es " + especie + ", su edad es " + edad + " y sus habitat son " + habitat[1] +" "+ habitat[2] +" "+ habitat[0];
	}
	

}
