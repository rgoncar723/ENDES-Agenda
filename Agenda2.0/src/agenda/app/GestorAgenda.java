package agenda.app;

import java.util.List;

import agenda.dominio.Agenda;
import agenda.dominio.Contacto;
import agenda.dominio.Direccion;
import agenda.dominio.Telefono;
import agenda.dominio.TipoTelefono;
import agenda.dominio.TipoVia;

public class GestorAgenda {

	private Consola consola;
	private Agenda agenda;

	public GestorAgenda(Consola consola, Agenda agenda) {
		this.consola = consola;
		this.agenda = agenda;
	}

	public void agregarContacto(Consola consola, Agenda agenda) {
		String nombre,apellidos,email;
		Contacto contacto;
		
		nombre= consola.leerTextoNoVacio("Nombre: ");
		apellidos= consola.leerTextoNoVacio("Apellidos: ");
		email= consola.leerTextoNoVacio("Email: ");
		
		contacto= agenda.crearContacto(nombre,apellidos,email);
		
		crearDireccion(contacto);
		crearTelefonos(contacto);
		System.out.printf("El id del contacto es: %d\n",contacto.getId());
	}

	private void crearDireccion(Contacto contacto) {
		TipoVia tipoVia;
		int numero;
		String bloque,escalera,portal,letra;
		Direccion direccion;
		
		tipoVia= elegirTipoVia();
		numero= consola.leerEntero("Número: ");
		bloque= consola.leerTexto("Bloque(opcional): ");
		escalera= consola.leerTexto("Escalera(opcional): ");
		portal= consola.leerTexto("Portal(opcional): ");
		letra= consola.leerTexto("Letra(opcional): ");
		
		direccion= new Direccion(tipoVia,numero,bloque,escalera,portal,letra);
		
		contacto.setDireccion(direccion);
	}

	private void crearTelefonos(Contacto contacto) {
		String numero;
		TipoTelefono tipoTelefono;
		int cantidad;
		Telefono telefono;
		
		cantidad= consola.leerEnteroRango("¿Cuántos números quieres añadir?: ", 1, 5);
		
		for(int i=0; i<cantidad; i++) {
			numero= consola.leerTextoNoVacio("Número: ");
			tipoTelefono= elegirTipoTelefono();
			
			telefono= new Telefono(numero,tipoTelefono);
			contacto.agregarTelefono(telefono);
		}
	}

	public void listarContactos() {
		
		if (agenda.listarContactos().isEmpty()) {
	        consola.escribirLinea("No hay contactos.");
	        return;
	    }
		
		for (Contacto c : agenda.listarContactos()) {
	        consola.escribirLinea(c.toString());
	    }
    }

	public void buscarContactos() {
		String texto;
		List<Contacto> resultados; 
		
		texto = consola.leerTextoNoVacio("Buscar por nombre: ");
		resultados = agenda.buscarPorNombre(texto);

		if (resultados.isEmpty()) {
		     consola.escribirLinea("No se encontraron contactos.");
		     return;
		    }

		for (Contacto c : resultados) {
		     consola.escribirLinea(c.toString());
		    }

	}

	public void borrarContacto() {
		int id;
		
		id = consola.leerEntero("ID del contacto a borrar: ");

	    if (agenda.eliminarContactoPorId(id)) {
	        consola.escribirLinea("Contacto eliminado.");
	    } else {
	        consola.escribirLinea("No existe un contacto con ese ID.");
	    }
	}

	public void agregarTelefono() {
		int id;
		Contacto contacto;
		String numero;
		TipoTelefono tipo;
		
		id = consola.leerEntero("ID del contacto: ");
	    contacto = agenda.obtenerPorId(id);

	    if (contacto == null) {
	        consola.escribirLinea("Contacto no encontrado.");
	        return;
	    }

	    numero = consola.leerTextoNoVacio("Número: ");
	    tipo = elegirTipoTelefono();

	    contacto.agregarTelefono(new Telefono(numero, tipo));
	    consola.escribirLinea("Teléfono añadido.");
	}

	private TipoVia elegirTipoVia() {
		int i,opcion;
		TipoVia[] valores;
		
		System.out.println("Tipo de vía:");
		valores = TipoVia.values();

		i = 0;
		while (i < valores.length) {
			System.out.println((i + 1) + ") " + valores[i]);
			i++;
		}

		opcion = consola.leerEnteroRango("Elige tipo (1-" + valores.length + "): ", 1, valores.length);
		return valores[opcion - 1];
	}

	private TipoTelefono elegirTipoTelefono() {
		int i,opcion;
		TipoTelefono[] valores;
		
		System.out.println("Tipo de teléfono:");
		valores = TipoTelefono.values();

		i = 0;
		while (i < valores.length) {
			System.out.println((i + 1) + ") " + valores[i]);
			i++;
		}

		opcion = consola.leerEnteroRango("Elige tipo (1-" + valores.length + "): ", 1, valores.length);
		return valores[opcion - 1];
	}
}