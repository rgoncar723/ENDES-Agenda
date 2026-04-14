package agenda.app;

import java.util.Scanner;

public class Consola {
	
	private Scanner sc;
	private static Consola consola;
	
	private Consola() {
        this.sc = new Scanner(System.in);
    }
	
	public static Consola getConsola() {
		if(consola==null) {
			consola= new Consola();
		}
		return consola;
	}

	public String leerTexto(String mensaje) {
		String text;
		
		escribir(mensaje);
		text = sc.nextLine();
		
		return text.trim();
	}
	
	public void cerrar() {
        this.sc.close();
    }
	
	public void escribirLinea(String texto) {
        System.out.println(texto);
    }
	
	public void escribir(String texto) {
        System.out.print(texto);
    }

	public String leerTextoNoVacio(String mensaje) {
		String text;
		
		text = "";
		while (text.isBlank()) {
			escribir(mensaje);
			text = sc.nextLine();
			text = text.trim();
			if (text.isBlank()) {
				escribirLinea("ERROR: No puede estar vacío.");
			}
		}
		return text;
	}

	public int leerEntero(String mensaje) {
		int number = 0;
		boolean ok = false;

		while (!ok) {
			escribir(mensaje);
			String text = sc.nextLine();
			text = text.trim();

			try {
				number = Integer.parseInt(text);
				ok = true;
			} catch (NumberFormatException e) {
				escribirLinea("ERROR: Introduce un número entero válido.");
			}
		}
		return number;
	}

	public int leerEnteroRango(String mensaje, int min, int max) {
		int number;
		
		number = leerEntero(mensaje);
		while (number < min || number > max) {
			escribirLinea("ERROR: Debe estar entre " + min + " y " + max + ".");
			number = leerEntero(mensaje);
		}
		return number;
	}
}