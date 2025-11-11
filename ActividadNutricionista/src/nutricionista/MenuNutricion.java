package nutricionista;

import java.io.File;
import java.util.Scanner;

public class MenuNutricion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Comentario de prueba
		
		int cont = 0;
		int opcionMenu = -1;
		String linea;
		
		try {
			
			File file = new File("C:\\Users\\1AWA-14\\eclipse-workspace\\ActividadNutricionista\\src\\nutricionista\\janariak.txt");
			Scanner scFile = new Scanner(file);
			
			while(scFile.hasNext()) {
				
				linea = scFile.nextLine();
				cont++;
				
			}
			
			scFile.close();
			
			String[] nombres = new String[cont];
			String[] estados = new String[cont];
			double[] kcal = new double[cont];
			double[] grasas = new double[cont];
			double[] prote = new double[cont];
			double[] carbo = new double[cont];
			String[] tipos = new String[cont];
			
			cargaArrays(nombres,estados,kcal,grasas,prote,carbo,tipos);
			
			System.out.println("-------------- | Nutricion | --------------");
			System.out.println("");
			System.out.println("1. Mostrar alimentos del mismo tipo");
			System.out.println("2. Media de calorias del mismo tipo");
			System.out.println("3. Cantidad del mismo tipo de alimentos");
			System.out.println("4. Mostrar valores nutricionales (dar estado)");
			System.out.println("5. Mostrar valores nutricionales (clasificado por estado)");
			System.out.println("0. SALIR");
			System.out.println("");
			System.out.println("-------------- | Nutricion | --------------");
			System.out.println("");
			
			while (opcionMenu != 0) {
				
				System.out.println("Elija que desea realizar: ");
				opcionMenu = Integer.parseInt(scan());
				
				switch (opcionMenu) {
				
					case 1:
						
						mostrarAlimentosMismoTipo(nombres,tipos);
						
						break;
						
					case 2:
						
						String alimento = "";
						
						System.out.println("Escriba un alimento para mostrar la media de calorias de su tipo: ");
						alimento = scan();
						
						System.out.println("La media de calorias es de: " + mediaKcalMismoTipoAlimento(nombres,kcal,tipos,alimento));
						
						break;
						
					case 3:
						
						cantidadMismoTipoAlimento(nombres,tipos);
						
						break;
						
					case 4:
						
						valorNutricionalConEstado(nombres,estados,kcal,grasas,prote,carbo,tipos);
						
						break;
						
					case 5:
						
						valorNutricionalClasificadoXEstado(nombres,estados,kcal,grasas,prote,carbo,tipos);
						
						break;

					default:
						
						if (opcionMenu != 0) {
							
							System.out.println("Opcion no valida, vuelva a intentarlo");
							
						} else {
							
							System.out.println("------------- | Menu cerrado | -------------");
							
						}
				
				}
				
			}
			
		} catch (Exception e) {
			
			e.printStackTrace();
			
		}
		
	}
	
	public static String scan () {
		
		String valor = "";
		
		Scanner sc = new Scanner (System.in);
		
		valor = sc.nextLine();
		
		return valor;
		
	}
	
	public static void cargaArrays (String[] nombres, String[] estados, double[] kcal, double[] grasas, double[] prote, double[] carbo, String[] tipos) {
		
		String[] valores;
		int cont = 0;
		String linea;
		
		try {
			
			File file = new File("C:\\Users\\1AWA-14\\eclipse-workspace\\ActividadNutricionista\\src\\nutricionista\\janariak.txt");
			Scanner scFile = new Scanner(file);
			
			while (scFile.hasNext()) {
				
				linea = scFile.nextLine();
				
				if (linea != null) {
					
				linea = linea.replace(",", ".");
				valores = linea.split(";");
				
				nombres[cont] = valores[0];
				estados[cont] = valores[1];
				kcal[cont] = Double.valueOf(valores[2]);
				grasas[cont] = Double.valueOf(valores[3]);
				prote[cont] = Double.valueOf(valores[4]);
				carbo[cont] = Double.valueOf(valores[5]);
				tipos[cont] = valores[6];
				
				cont++;
				
				}
				
			}
					
			scFile.close();
			
		} catch (Exception e) {
			
			e.printStackTrace();
			
		}
		
	}
	
	public static void mostrarAlimentosMismoTipo (String[] nombres, String[] tipos) {
		
		String alimento = "";
		
		System.out.println("Escriba el alimento del que quiere listar los alimentos de su tipo: ");
		alimento = scan();
		
		for (int i = 0;i < nombres.length;i++) {
			
			if (nombres[i].equalsIgnoreCase(alimento)) {
				
				for (int j = 0;j < nombres.length;j++) {
					
					if (tipos[j].equals(tipos[i])) {
						
						System.out.println(nombres[j]);
						
					}
					
				}
				
				break;
				
			}
			
		}
		
	}
	
	public static double mediaKcalMismoTipoAlimento (String[] nombres, double[] kcal, String[] tipos, String alimento) {
		
		double media = 0;
		double sumaKcal = 0;
		int cont = 0;
		
		for (int i = 0;i < nombres.length;i++) {
			
			if (nombres[i].equalsIgnoreCase(alimento)) {
				
				for (int j = 0;j < nombres.length;j++) {
					
					if (tipos[j].equals(tipos[i])) {
						
						sumaKcal += kcal[j];
						cont++;
						
					}
					
				}
				
			}
			
		}
		
		media = sumaKcal / cont;
		
		return media;
		
	}
	
	public static void cantidadMismoTipoAlimento (String[] nombres, String[] tipos) {
		
		int cont = 0;
		String alimento = "";
		
		System.out.println("Escriba un alimento para mostrar la cantidad de alimentos del mismo tipo: ");
		alimento = scan();
		
		for (int i = 0;i < nombres.length;i++) {
			
			if (nombres[i].equalsIgnoreCase(alimento)) {
				
				for (int j = 0;j < nombres.length;j++) {
					
					if (tipos[j].equals(tipos[i])) {
						
						cont++;
						
					}
					
				}
				
			}
			
		}
		
		System.out.println("La cantidad es de " + cont);
		
	}
	
	public static void valorNutricionalConEstado (String[] nombres, String[] estados, double[] kcal, double[] grasas, double[] prote, double[] carbo, String[] tipos) {
		
		String alimento = "";
		String estado = "";
		
		System.out.println("Escriba el alimento del que quiere ver los nutrientes: ");
		alimento = scan();
		
		System.out.println("Escriba el estado del alimento: ");
		estado = scan();
		
		for (int i = 0;i < nombres.length;i++) {
			
			if (nombres[i].equalsIgnoreCase(alimento) && estados[i].equals(estado)) {
				
				System.out.println("Alimento: " + nombres[i]);
				System.out.println("Estado: " + estados[i]);
				System.out.println("Calorias: " + kcal[i]);
				System.out.println("Grasas: " + grasas[i]);
				System.out.println("Proteinas: " + prote[i]);
				System.out.println("Carbohidratos: " + carbo[i]);
				System.out.println("Tipo: " + tipos[i]);
				
				break;
				
			}
			
		}
		
	}
	
	public static void valorNutricionalClasificadoXEstado(String[] nombres, String[] estados, double[] kcal, double[] grasas, double[] prote, double[] carbo, String[] tipos) {
		
		String alimento = "";
		
		System.out.println("Escriba el alimento del que quiere ver los nutrientes: ");
		alimento = scan();
		
		for (int i = 0;i < nombres.length;i++) {
			
			if (nombres[i].equalsIgnoreCase(alimento)) {
				
				System.out.println("\n-----------------------------------\n");
				System.out.println("Alimento: " + nombres[i]);
				System.out.println("Estado: " + estados[i]);
				System.out.println("Calorias: " + kcal[i]);
				System.out.println("Grasas: " + grasas[i]);
				System.out.println("Proteinas: " + prote[i]);
				System.out.println("Carbohidratos: " + carbo[i]);
				System.out.println("Tipo: " + tipos[i]);
				System.out.println("\n-----------------------------------");
					
			}
			
		}
		
	}

}
