package agenda.app;

public class Menu {
	
	private Consola consola;
	
	public Menu(Consola consola) {
		this.consola=consola;
	}

	 public void mostrar() {
	        consola.escribirLinea("\n====== AGENDA ======\n"
	        		+ "1) Añadir contacto\n"
	        		+ "2) Listar contactos\n"
	        		+ "3) Buscar contacto\n"
	        		+ "4) Borrar contacto por ID\n"
	        		+ "5) Añadir teléfono a contacto\n"
	        		+ "0) Salir\n"
	        		+ "==============================");
	        
	    }
	 public int leerOpcion() {
		 int option;
		 option= consola.leerEnteroRango("Elige una de las opciones del menú: ",0,5);
		 return option;
	 }
}