package agenda.app;

import agenda.dominio.Agenda;

public class Main {

	public static void main(String[] args) {
		
		Consola consola= Consola.getConsola();
		Menu menu= new Menu(consola);
		Agenda agenda= new Agenda();
		GestorAgenda gestor= new GestorAgenda(consola,agenda);
		int opcion;

		
		do {
			menu.mostrar();
			opcion=menu.leerOpcion();
			switch(opcion) {
			case 0 -> consola.escribir("Saliendo del programa...");
			case 1 -> gestor.agregarContacto(consola, agenda);
			case 2 -> gestor.listarContactos();
			case 3 -> gestor.buscarContactos();
			case 4 -> gestor.borrarContacto();
			case 5 -> gestor.agregarTelefono();
			default -> consola.escribir("Opción inválida");
			}
		}while(opcion != 0);
		
		consola.escribir("¡Hasta la próxima!");

	}
}