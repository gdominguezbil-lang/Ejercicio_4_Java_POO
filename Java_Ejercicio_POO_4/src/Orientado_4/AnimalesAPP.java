package Orientado_4;

import java.io.*;
import java.util.Scanner;
import java.util.ArrayList;

public class AnimalesAPP {

	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc = new Scanner(System.in);
		File file = new File("./src/info.txt");
		Scanner scRead1 = new Scanner(file);

		ArrayList<Animales> animalesList = new ArrayList<Animales>();
		int numeritos;

		String linea = "";
		String[] cargar;
		
		
		
		while (scRead1.hasNextLine()) {
			String ValorHabitat[] = new String[3];
			Animales Animales = new Animales();
			linea = scRead1.nextLine();
			cargar = linea.split("::");
			Animales.setNombre(cargar[0]);
			Animales.setEspecie(cargar[1]);
			Animales.setEdad(Integer.valueOf(cargar[2]));
			ValorHabitat[0] = cargar[3];
			ValorHabitat[1] = cargar[4];
			ValorHabitat[2] = cargar[5];
			Animales.setHabitat(ValorHabitat);
			animalesList.add(Animales);
		}
		scRead1.close();
		
		do {
			System.out.println("[1]: Visualizar los datos de 2 animales\n[2]: Visualizar el animal más longevo\n[3]: Visualizar"
					+ " los habitats del animal que decida el usuario\n[4]: Salir");
			numeritos = Integer.parseInt(sc.nextLine());
			
			switch(numeritos) {
				case 1:
					visualizarDatos(animalesList);
					break;
				case 2:
					masLongevo(animalesList);
					break;
				case 3:
					habitatsDelAnimalDecidido(animalesList, sc);
					break;
				case 4:
					System.out.println("Saliendo del sistema...");
					break;
				default:
			}
		} while(numeritos != 4);
		
		sc.close();
	}
	
	private static void visualizarDatos(ArrayList<Animales> animalesList) {
		for(int i = 0; i < 2; i++) {
			System.out.println(animalesList.get(i).toString());
		}
	}
	
	private static void masLongevo(ArrayList<Animales> animalesList) {
		int numLongevo = 0;
		int pos = 0;
		for(int i = 0; i < animalesList.size(); i++) {
			if(animalesList.get(i).getEdad() > numLongevo) {
				numLongevo = animalesList.get(i).getEdad();
				pos = i;
			}
		}
		System.out.println("El animal mas longevo, con una cantidad de " + numLongevo + " años, es el " + animalesList.get(pos).getNombre());
	}
	
	private static void habitatsDelAnimalDecidido(ArrayList<Animales> animalesList, Scanner sc) {
		System.out.println("Introduce el animal que quieras visualizar sus habitats: ");
		String introd = "";
		int pos = 0;
		introd = sc.nextLine();
		for(int i = 0; i < animalesList.size(); i++) {
			if(introd.equalsIgnoreCase(animalesList.get(i).getNombre())) {
				pos = i;
				break;
			}
		}
		System.out.println("Los habitats del " + animalesList.get(pos).getNombre() + " son " + animalesList.get(pos).getHabitat()[0] + ", " + 
		animalesList.get(pos).getHabitat()[1] + ", " + animalesList.get(pos).getHabitat()[2]);
	}
	
	
}
