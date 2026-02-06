package main;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.time.Period;
import java.time.temporal.ChronoUnit;

import modelo.Adoptante;
import modelo.Animal;
import modelo.EstadoSalud;
import modelo.Gato;
import modelo.Otro;
import modelo.Perro;
import modelo.Tamanio;
import utilidades.Util;

public class Main {

	public static void main(String[] args) {

		int opc;

		do {
			menu();
			switch (opc = Util.leerInt("Seleccione una opción: ")) {
			case 1:
				AltaA();
				break;
			case 2:
				GestionAdoptantesAdopciones();
				break;
			case 3:
				EstadisticasOcup();
				break;
			case 4:
				AceptarTramites();
				break;
			case 5:
				VerAdoptantesAdopciones();
				break;
			case 6:
				ModificarAnimal();
				break;
			case 7:
				BajaAnimal();
				break;
			case 8:
				System.out.println("Gracias por usar el programa...");
				break;
			default:

				break;
			}
		} while (opc != 8);
	}

	/**
	 * Submenú para dar de alta un animal. Permite elegir el tipo: perro, gato u
	 * otros. Repite el menú hasta que el usuario introduce una opción válida.
	 */
	private static void AltaA() {
		int opc; // opción elegida por el usuario
		boolean valido = false; // controla que se elija una opción correcta

		do {
			System.out.println("======================================");
			System.out.println("1. PERRO");
			System.out.println("2. GATO");
			System.out.println("3. OTROS");
			System.out.println("======================================");

			opc = Util.leerInt("Introduce una opción"); // lectura segura del número

			switch (opc) {
			case 1:
				altaPerro(); // llama al alta de perros
				valido = true;
				break;
			case 2:
				altaGato(); // llama al alta de gatos
				valido = true;
				break;
			case 3:
				altaOtros(); // llama al alta de otros animales
				valido = true;
				break;
			default:
				System.err.println("Opción incorrecta, inténtalo de nuevo.");
			}
		} while (!valido); // repite hasta que sea válido
	}

	/**
	 * Registra animales que no son perros ni gatos. Genera chip automático y guarda
	 * el objeto en fichero.
	 */
	private static void altaOtros() {
		String chip; // identificador único
		String nombre;
		String personalidad;
		LocalDate fechaIngreso; // fecha actual
		LocalDate fechaNac;
		EstadoSalud estadoSalud = null;
		Tamanio tamanio = null;
		String especie;
		boolean necesitaTerrario;
		boolean exotico;

		File fichero = new File("animales.obj"); // fichero de almacenamiento
		ArrayList<Animal> lista = new ArrayList<>();

		// Si ya existe fichero, se carga la lista guardada
		if (fichero.exists()) {
			lista = leerObjeto(fichero);
		}

		// Genera chip automático con contador
		int contador = lista.size() + 1;
		chip = String.format("otr-%03d", contador);

		System.out.println("Código generado: " + chip);

		// Entrada de datos del animal
		nombre = Util.introducirCadena("Nombre del animal: ");
		personalidad = Util.introducirCadena("Personalidad: ");
		fechaIngreso = LocalDate.now();
		fechaNac = Util.pidoFechaDMA("Fecha de nacimiento (dd-mm-yyyy): ");

		boolean correcto = false;

		// Validación del estado de salud
		do {
			try {
				estadoSalud = EstadoSalud.valueOf(
						Util.introducirCadena("Estado de salud (SANO, EN_TRATAMIENTO, CUARENTENA): ").toUpperCase());
				correcto = true;
			} catch (IllegalArgumentException e) {
				System.err.println("Estado no válido. Inténtalo otra vez.");
			}
		} while (!correcto);

		correcto = false;

		// Validación del tamaño
		do {
			try {
				tamanio = Tamanio.valueOf(Util.introducirCadena("Tamaño (PEQUEÑO/MEDIANO/GRANDE): ").toUpperCase());
				correcto = true;
			} catch (IllegalArgumentException e) {
				System.out.println("❌ Tamaño no válido. Inténtalo otra vez.");
			}
		} while (!correcto);

		especie = Util.introducirCadena("Especie: ");
		necesitaTerrario = Util.leerRespuesta("¿Necesita terrario?: (Si/No)");
		exotico = Util.leerRespuesta("¿Es un animal Exotico?: (Si/No)");

		// Creación del objeto
		Otro otro = new Otro(especie, chip, nombre, personalidad, fechaIngreso, fechaNac, estadoSalud, tamanio,
				necesitaTerrario, exotico);

		lista.add(otro); // se añade a la lista

		// Guardado en fichero
		if (guardarObjeto(lista, fichero)) {
			System.out.println("Animal registrado correctamente.");
		} else {
			System.err.println("No se pudo registrar el animal.");
		}
	}

	/**
	 * Registra un gato en el sistema. Genera chip automático y guarda en fichero.
	 */
	private static void altaGato() {
		String chip;
		String nombre;
		String personalidad;
		LocalDate fechaIngreso;
		LocalDate fechaNac;
		EstadoSalud estadoSalud = null;
		Tamanio tamanio = null;
		String raza;
		String color;

		File fichero = new File("animales.obj");
		ArrayList<Animal> lista = new ArrayList<>();

		if (fichero.exists()) {
			lista = leerObjeto(fichero);
		}

		int contador = lista.size() + 1;
		chip = String.format("gat-%03d", contador);

		System.out.println("Código generado: " + chip);

		nombre = Util.introducirCadena("Nombre del gato: ");
		personalidad = Util.introducirCadena("Personalidad: ");
		fechaIngreso = LocalDate.now();
		fechaNac = Util.pidoFechaDMA("Fecha de nacimiento (dd-mm-yyyy): ");

		boolean correcto = false;

		// Validación estado salud
		do {
			try {
				estadoSalud = EstadoSalud.valueOf(
						Util.introducirCadena("Estado de salud (SANO, EN_TRATAMIENTO, CUARENTENA): ").toUpperCase());
				correcto = true;
			} catch (IllegalArgumentException e) {
				System.err.println("Estado no válido. Inténtalo otra vez.");
			}
		} while (!correcto);

		correcto = false;

		// Validación tamaño
		do {
			try {
				tamanio = Tamanio.valueOf(Util.introducirCadena("Tamaño (PEQUEÑO/MEDIANO/GRANDE): ").toUpperCase());
				correcto = true;
			} catch (IllegalArgumentException e) {
				System.out.println("❌ Tamaño no válido. Inténtalo otra vez.");
			}
		} while (!correcto);

		raza = Util.introducirCadena("Raza: ");
		color = Util.introducirCadena("Color: ");

		// Creación del gato
		Gato gato = new Gato(raza, color, chip, nombre, personalidad, fechaIngreso, fechaNac, estadoSalud, tamanio);

		lista.add(gato);

		if (guardarObjeto(lista, fichero)) {
			System.out.println("Gato registrado correctamente.");
		} else {
			System.err.println("No se pudo registrar el animal.");
		}
	}

	/**
	 * Registra un perro en el sistema. Genera chip automático y guarda en fichero.
	 */
	private static void altaPerro() {
		String chip;
		String nombre;
		String personalidad;
		LocalDate fechaIngreso;
		LocalDate fechaNac;
		EstadoSalud estadoSalud = null;
		Tamanio tamanio = null;
		String raza;
		String pelaje;

		File fichero = new File("animales.obj");
		ArrayList<Animal> lista = new ArrayList<>();

		if (fichero.exists()) {
			lista = leerObjeto(fichero);
		}

		int contador = lista.size() + 1;
		chip = String.format("per-%03d", contador);

		System.out.println("Código generado: " + chip);

		nombre = Util.introducirCadena("Nombre del perro: ");
		personalidad = Util.introducirCadena("Personalidad: ");
		fechaIngreso = LocalDate.now();
		fechaNac = Util.pidoFechaDMA("Fecha de nacimiento (dd-mm-yyyy): ");

		boolean correcto = false;

		// Validación estado salud
		do {
			try {
				estadoSalud = EstadoSalud.valueOf(
						Util.introducirCadena("Estado de salud (SANO, EN_TRATAMIENTO, CUARENTENA): ").toUpperCase());
				correcto = true;
			} catch (IllegalArgumentException e) {
				System.err.println("Estado no válido. Inténtalo otra vez.");
			}
		} while (!correcto);

		correcto = false;

		// Validación tamaño
		do {
			try {
				tamanio = Tamanio.valueOf(Util.introducirCadena("Tamaño (PEQUENIO/MEDIANO/GRANDE): ").toUpperCase());
				correcto = true;
			} catch (IllegalArgumentException e) {
				System.out.println("❌ Tamaño no válido. Inténtalo otra vez.");
			}
		} while (!correcto);

		raza = Util.introducirCadena("Raza: ");
		pelaje = Util.introducirCadena("Tipo de pelaje: ");

		// Creación del perro
		Perro perro = new Perro(raza, pelaje, chip, nombre, personalidad, fechaIngreso, fechaNac, estadoSalud, tamanio);

		lista.add(perro);

		if (guardarObjeto(lista, fichero)) {
			System.out.println("✅ Perro registrado correctamente.");
		} else {
			System.out.println("❌ No se pudo registrar el animal.");
		}
	}

	/**
	 * Lee un fichero serializado que contiene animales. Devuelve una lista con los
	 * objetos Animal almacenados. Si el fichero no existe o está corrupto, devuelve
	 * una lista vacía.
	 */
	public static ArrayList<Animal> leerObjeto(File fichero) {
		ArrayList<Animal> lista = new ArrayList<>(); // lista donde se cargarán los animales

		// Si el fichero no existe, devuelve lista vacía
		if (!fichero.exists())
			return lista;

		// Apertura del flujo de lectura de objetos
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fichero))) {

			Object obj = ois.readObject(); // lectura del objeto completo del fichero

			// Se comprueba que el objeto leído es una lista
			if (obj instanceof ArrayList<?>) {
				for (Object o : (ArrayList<?>) obj) {
					// Solo se añaden elementos que sean realmente Animal
					if (o instanceof Animal) {
						lista.add((Animal) o);
					}
				}
			}

		} catch (Exception e) {
			// Error típico: archivo vacío o corrupto
			System.out.println("❌ Error leyendo animales.obj (archivo corrupto o vacío)");
		}
		return lista; // devuelve la lista cargada
	}

	/**
	 * Guarda la lista de animales en un fichero serializado. Devuelve true si se
	 * guarda correctamente.
	 */
	public static boolean guardarObjeto(ArrayList<Animal> lista, File fichero) {
		// Apertura del flujo de escritura de objetos
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fichero))) {
			oos.writeObject(lista); // escribe la lista completa
			return true; // guardado correcto
		} catch (Exception e) {
			System.err.println("Error guardando animales.obj");
			e.printStackTrace(); // muestra detalles del error
			return false; // guardado fallido
		}
	}

	@SuppressWarnings("unchecked")
	private static void GestionAdoptantesAdopciones() {
		// Ficheros del sistema
		File ficheroAnimales = new File("animales.obj");
		File ficheroPendientes = new File("pendientes.obj");
		File ficheroAdoptantes = new File("adoptantes.obj");

		// Carga animales del refugio
		ArrayList<Animal> animales = leerObjeto(ficheroAnimales);

		// Listas
		ArrayList<String> pendientes = new ArrayList<>(); // trámites pendientes
		ArrayList<Adoptante> adoptantes = new ArrayList<>(); // adoptantes registrados

		// Carga trámites pendientes si existe el fichero
		if (ficheroPendientes.exists()) {
			try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ficheroPendientes))) {
				pendientes = (ArrayList<String>) ois.readObject();
			} catch (Exception e) {
				pendientes = new ArrayList<>(); // si falla, lista vacía
			}
		}

		// Carga adoptantes si existe el fichero
		if (ficheroAdoptantes.exists()) {
			try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ficheroAdoptantes))) {
				adoptantes = (ArrayList<Adoptante>) ois.readObject();
			} catch (Exception e) {
				adoptantes = new ArrayList<>(); // si falla, lista vacía
			}
		}

		// Si no hay animales, se cancela el proceso
		if (animales.isEmpty()) {
			System.out.println("No hay animales disponibles en el refugio.");
			return;
		}

		// Solicita DNI del adoptante
		System.out.println("Introduce el DNI del adoptante:");
		String dni = Util.leerDNI();

		// Busca si el adoptante ya existe
		Adoptante adoptante = null;
		for (Adoptante a : adoptantes) {
			if (a.getDni().equalsIgnoreCase(dni)) {
				adoptante = a;
				break;
			}
		}

		// Si existe → se muestra
		if (adoptante != null) {
			System.out.println("Adoptante encontrado:");
			adoptante.visualizar();
		}
		// Si no existe → se registra nuevo adoptante
		else {
			System.out.println("Adoptante no encontrado. Registrando nuevo adoptante...");
			String nombre = Util.introducirCadena("Nombre: ");
			String apellido = Util.introducirCadena("Apellido: ");
			LocalDate fechaNac = Util.pidoFechaDMA("Fecha de nacimiento (dd-mm-yyyy): ");

			adoptante = new Adoptante(dni, nombre, apellido, fechaNac, new HashMap<>());
			adoptantes.add(adoptante);
			System.out.println("Adoptante registrado correctamente.");
		}

		// Selección del tipo de animal a solicitar
		System.out.println("¿Qué tipo de animal desea solicitar?");
		System.out.println("1. Perro");
		System.out.println("2. Gato");
		System.out.println("3. Otros");
		int tipo = Util.leerInt(1, 3, "Seleccione una opción: ");

		// Filtra animales sanos según tipo
		ArrayList<Animal> disponibles = new ArrayList<>();
		for (Animal a : animales) {
			if (tipo == 1 && a instanceof Perro && a.getEstadoSalud() == EstadoSalud.SANO)
				disponibles.add(a);
			else if (tipo == 2 && a instanceof Gato && a.getEstadoSalud() == EstadoSalud.SANO)
				disponibles.add(a);
			else if (tipo == 3 && a instanceof Otro && a.getEstadoSalud() == EstadoSalud.SANO)
				disponibles.add(a);
		}

		// Si no hay disponibles → se cancela
		if (disponibles.isEmpty()) {
			System.out.println("No hay animales disponibles de ese tipo en estado SANO.");
			return;
		}

		// Muestra animales disponibles
		System.out.println("Animales disponibles:");
		for (Animal a : disponibles) {
			System.out.println(a.getChip() + " - " + a.getNombre());
		}

		// Selección del animal por chip
		Animal animalSeleccionado = null;
		do {
			String chip = Util.introducirCadena("Introduce el chip del animal: ");
			animalSeleccionado = null;

			for (Animal a : disponibles) {
				if (a.getChip().equalsIgnoreCase(chip)) {
					animalSeleccionado = a;
					break;
				}
			}

			if (animalSeleccionado == null) {
				System.err.println("Chip no encontrado o animal no disponible. Inténtalo otra vez.");
			}

		} while (animalSeleccionado == null);

		// Crea trámite pendiente en formato "dni;chip"
		String tramite = dni + ";" + animalSeleccionado.getChip();
		pendientes.add(tramite);

		// Guarda pendientes en fichero
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ficheroPendientes))) {
			oos.writeObject(pendientes);
			System.out.println("Solicitud de adopción registrada correctamente.");
		} catch (Exception e) {
			System.err.println("Error al guardar el trámite pendiente.");
		}

		// Asegura que todos los adoptantes tengan mapa de adopciones
		for (Adoptante a : adoptantes) {
			if (a.getAnimalesAdoptados() == null) {
				a.setAnimalesAdoptados(new HashMap<>());
			}
		}

		// Guarda adoptantes actualizados
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ficheroAdoptantes))) {
			oos.writeObject(adoptantes);
		} catch (Exception e) {
			System.out.println("❌ Error al guardar adoptantes.");
			e.printStackTrace();
		}
	}

	@SuppressWarnings("unchecked")
	private static void AceptarTramites() {

		// Ficheros del sistema
		File ficheroPendientes = new File("pendientes.obj");
		File ficheroAnimales = new File("animales.obj");
		File ficheroAdoptantes = new File("adoptantes.obj");

		// Si no hay fichero de pendientes → no hay trámites
		if (!ficheroPendientes.exists()) {
			System.out.println("No hay trámites pendientes.");
			return;
		}

		// Listas de trabajo
		ArrayList<String> pendientes = new ArrayList<>();
		ArrayList<Animal> animales = leerObjeto(ficheroAnimales); // carga animales
		ArrayList<Adoptante> adoptantes = new ArrayList<>();

		// Limpia posibles animales corruptos o nulos
		animales.removeIf(a -> a == null || a.getChip() == null);

		// Lee trámites pendientes del fichero
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ficheroPendientes))) {
			pendientes = (ArrayList<String>) ois.readObject();
		} catch (Exception e) {
			System.err.println("Error al leer pendientes.");
			return;
		}

		// Carga adoptantes si existen
		if (ficheroAdoptantes.exists()) {
			try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ficheroAdoptantes))) {
				adoptantes = (ArrayList<Adoptante>) ois.readObject();
			} catch (Exception e) {
				adoptantes = new ArrayList<>();
			}
		}

		// Solicita DNI para buscar trámites pendientes
		System.out.println("Introduce DNI del adoptante para ver sus trámites pendientes:");
		String dni = Util.leerDNI();

		// Filtra trámites que pertenecen a ese DNI
		ArrayList<String> pendientesDelDNI = new ArrayList<>();
		for (String t : pendientes) {
			if (t != null && t.startsWith(dni)) {
				pendientesDelDNI.add(t);
			}
		}

		// Si no tiene trámites pendientes → salir
		if (pendientesDelDNI.isEmpty()) {
			System.out.println("No hay trámites pendientes para este DNI.");
			return;
		}

		// Busca adoptante en el sistema
		Adoptante adoptante = null;
		for (Adoptante a : adoptantes) {
			if (a.getDni().equalsIgnoreCase(dni)) {
				adoptante = a;
				break;
			}
		}

		// Si no existe → lo registra
		if (adoptante == null) {
			System.out.println("❌ Adoptante no encontrado. Registrando nuevo adoptante...");
			String nombre = Util.introducirCadena("Nombre: ");
			String apellido = Util.introducirCadena("Apellido: ");
			LocalDate fechaNac = Util.pidoFechaDMA("Fecha de nacimiento (dd-mm-yyyy): ");
			adoptante = new Adoptante(dni, nombre, apellido, fechaNac, new HashMap<>());
			adoptantes.add(adoptante);
			System.out.println("Adoptante registrado correctamente.");
		}

		// Recorre cada trámite pendiente del adoptante
		for (String t : pendientesDelDNI) {

			// Separa DNI y chip del formato "dni;chip"
			int sep = t.indexOf(';');
			if (sep == -1)
				continue;
			String chip = t.substring(sep + 1);

			// Busca el animal correspondiente
			Animal seleccionado = null;
			for (Animal a : animales) {
				if (a != null && a.getChip() != null && a.getChip().equalsIgnoreCase(chip)) {
					seleccionado = a;
					break;
				}
			}

			// Si el animal no existe → se ignora
			if (seleccionado == null) {
				continue;
			}

			// Solo se pueden adoptar animales sanos
			if (seleccionado.getEstadoSalud() != EstadoSalud.SANO) {
				System.err.println("El animal está en cuarentena o en tratamiento, no se puede adoptar.");
				continue;
			}

			// Muestra datos del animal
			System.out.println("Trámite pendiente para el siguiente animal:");
			seleccionado.visualizar();

			// Confirma aceptación del trámite
			boolean aceptar = Util.leerRespuesta("¿Desea aceptar este trámite? (Si/No)");

			if (aceptar) {
				// Registra adopción
				adoptante.getAnimalesAdoptados().put(seleccionado.getChip(), seleccionado);

				// Elimina animal del refugio
				animales.remove(seleccionado);

				// Quita trámite pendiente
				pendientes.remove(t);

				System.out.println("Trámite aceptado y adopción registrada correctamente.");
			} else {
				System.err.println("Trámite rechazado.");
			}
		}

		// Guarda animales actualizados
		guardarObjeto(animales, ficheroAnimales);

		// Guarda pendientes actualizados
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ficheroPendientes))) {
			oos.writeObject(pendientes);
		} catch (Exception e) {
			System.err.println("Error al actualizar trámites pendientes.");
		}

		// Guarda adoptantes actualizados
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ficheroAdoptantes))) {
			oos.writeObject(adoptantes);
		} catch (Exception e) {
			System.err.println("Error al guardar adoptantes.");
			e.printStackTrace();
		}
	}

	private static void EstadisticasOcup() {
		// Fichero donde se guardan los animales
		File ficheroAnimales = new File("animales.obj");

		// Carga la lista de animales
		ArrayList<Animal> lista = leerObjeto(ficheroAnimales);

		// Si no hay animales → no se pueden mostrar estadísticas
		if (lista.isEmpty()) {
			System.out.println("No hay animales en el refugio para mostrar estadísticas.");
			return;
		}

		// Menú de estadísticas
		System.out.println("--- ESTADÍSTICAS Y OCUPACIÓN ---");
		System.out.println("1. Listado por tiempo en el refugio (Mayor a Menor)");
		System.out.println("2. Listado por edad (Menor a Mayor)");

		// Lee la opción elegida
		int opcion = Util.leerInt("Seleccione una opción: ");

		// Ejecuta la estadística seleccionada
		switch (opcion) {
		case 1:
			mostrarPorEstancia(lista); // ordena por días en refugio
			break;
		case 2:
			mostrarPorEdad(lista); // ordena por edad
			break;
		default:
			System.out.println("Opción no válida.");
			break;
		}
	}

	private static void mostrarPorEstancia(ArrayList<Animal> lista) {
		// Ordena animales por fecha de ingreso (más antiguos primero)
		lista.sort(Comparator.comparing(Animal::getFechaIngreso));

		long totalDias = 0; // acumulador para calcular media

		// Cabecera del listado
		System.out.println("\n--- LISTADO POR TIEMPO DE ESTANCIA ---");
		System.out.printf("%-10s %-15s %-15s %-10s\n", "CHIP", "NOMBRE", "INGRESO", "DÍAS");
		System.out.println("------------------------------------------------------------");

		// Recorre cada animal y calcula días en refugio
		for (Animal a : lista) {
			long dias = ChronoUnit.DAYS.between(a.getFechaIngreso(), LocalDate.now());
			totalDias += dias;

			System.out.printf("%-10s %-15s %-15s %-10d\n", a.getChip(), a.getNombre(), a.getFechaIngreso(), dias);
		}

		// Calcula media de estancia
		double media = (double) totalDias / lista.size();

		System.out.println("------------------------------------------------------------");
		System.out.printf("Media de estancia: %.2f días\n", media);

		// Muestra total de adopciones realizadas
		System.out.println("Total adopciones con éxito: " + contarAdopcionesExitosas());
	}

	private static void mostrarPorEdad(ArrayList<Animal> lista) {
		// Ordena por fecha de nacimiento (jóvenes primero)
		lista.sort(Comparator.comparing(Animal::getFechaNac).reversed());

		int sumaEdades = 0; // acumulador de edades

		// Cabecera del listado
		System.out.println("\n--- LISTADO POR EDAD (MENOR A MAYOR) ---");
		System.out.printf("%-10s %-15s %-15s %-10s\n", "CHIP", "NOMBRE", "NACIMIENTO", "EDAD");
		System.out.println("------------------------------------------------------------");

		// Recorre animales y calcula edad
		for (Animal a : lista) {
			int edad = Period.between(a.getFechaNac(), LocalDate.now()).getYears();
			sumaEdades += edad;

			System.out.printf("%-10s %-15s %-15s %-10d años\n", a.getChip(), a.getNombre(), a.getFechaNac(), edad);
		}

		// Calcula media de edad
		double mediaEdad = (double) sumaEdades / lista.size();

		System.out.println("------------------------------------------------------------");
		System.out.printf("Media de edad: %.2f años\n", mediaEdad);

		// Muestra total de adopciones realizadas
		System.out.println("Total adopciones con éxito: " + contarAdopcionesExitosas());
	}

	private static int contarAdopcionesExitosas() {
		// Fichero donde se guardan adopciones realizadas
		File fAdopciones = new File("adopciones.obj");

		// Si no existe → no hay adopciones
		if (!fAdopciones.exists())
			return 0;

		// Intenta leer la lista de adopciones
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fAdopciones))) {

			ArrayList<?> realizadas = (ArrayList<?>) ois.readObject();

			// Devuelve número de adopciones
			return realizadas.size();

		} catch (Exception e) {

			// Si hay error, se considera 0
			return 0;
		}
	}

	private static void VerAdoptantesAdopciones() {

		// Ficheros del sistema
		File fPendientes = new File("pendientes.obj");
		File fAdopciones = new File("adopciones.obj");
		File fAdoptantes = new File("adoptantes.obj");

		// Cabecera sección pendientes
		System.out.println("\n===== 📌 TRÁMITES PENDIENTES =====");

		// Si no existe fichero → no hay pendientes
		if (!fPendientes.exists()) {
			System.out.println("No hay trámites pendientes.");
		} else {

			// Intenta leer pendientes del fichero
			try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fPendientes))) {

				@SuppressWarnings("unchecked")
				ArrayList<String> pendientes = (ArrayList<String>) ois.readObject();

				// Si lista vacía
				if (pendientes.isEmpty()) {
					System.out.println("No hay trámites pendientes.");
				} else {

					// Muestra cada trámite (dni;chip)
					for (String tramite : pendientes) {
						String[] partes = tramite.split(";");
						System.out.println("DNI: " + partes[0] + " | CHIP: " + partes[1]);
					}
				}

			} catch (Exception e) {
				System.out.println("Error leyendo trámites pendientes.");
			}
		}

		// Cabecera sección adopciones realizadas
		System.out.println("\n===== ADOPCIONES REALIZADAS =====");

		// Si no existe fichero, no hay adopciones
		if (!fAdopciones.exists()) {
			System.out.println("No hay adopciones registradas.");
		} else {

			// Intenta leer adopciones del fichero
			try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fAdopciones))) {

				@SuppressWarnings("unchecked")
				ArrayList<String> realizadas = (ArrayList<String>) ois.readObject();

				// Si lista vacía
				if (realizadas.isEmpty()) {
					System.out.println("No hay adopciones registradas.");
				} else {

					// Muestra cada adopción
					for (String tramite : realizadas) {
						String[] partes = tramite.split(";");
						System.out.println("DNI: " + partes[0] + " | CHIP: " + partes[1]);
					}
				}

			} catch (Exception e) {
				System.out.println("Error leyendo adopciones realizadas.");
			}
		}

		// Cabecera sección adoptantes
		System.out.println("\n=====  ADOPTANTES REGISTRADOS =====");

		// Si no existe fichero
		if (!fAdoptantes.exists()) {
			System.out.println("No hay fichero de adoptantes (aún no se está usando).");
			return;
		}

		// Lee adoptantes del fichero
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fAdoptantes))) {

			@SuppressWarnings("unchecked")
			ArrayList<Adoptante> adoptantes = (ArrayList<Adoptante>) ois.readObject();

			// Si lista vacía
			if (adoptantes.isEmpty()) {
				System.out.println("No hay adoptantes registrados.");
			} else {

				// Muestra información de cada adoptante
				for (Adoptante a : adoptantes) {
					a.visualizar();
					System.out.println("---------------------------");
				}
			}

		} catch (Exception e) {
			System.out.println("Error leyendo adoptantes.");
		}
	}

	private static void ModificarAnimal() {
		// Fichero original y fichero temporal
		File ficheroOriginal = new File("animales.obj");
		File ficheroNuevo = new File("animales_temp.obj");

		// Se carga la lista de animales desde el fichero
		ArrayList<Animal> lista = leerObjeto(ficheroOriginal);

		// Si no hay animales registrados
		if (lista.isEmpty()) {
			System.out.println("No hay animales registrados para modificar.");
			return;
		}

		// Solicita el chip del animal a modificar
		String chipBusqueda = Util.introducirCadena("Introduce el chip del animal a modificar: ");
		boolean encontrado = false;

		// Busca el animal en la lista
		for (Animal a : lista) {
			if (a.getChip().equalsIgnoreCase(chipBusqueda)) {

				encontrado = true;
				System.out.println("Animal encontrado: " + a.getNombre());

				// Modificación del nombre (opcional)
				String nuevoNombre = Util.introducirCadena("Nuevo nombre (deja vacío para no cambiar): ");
				if (!nuevoNombre.isBlank())
					a.setNombre(nuevoNombre);

				// Modificación de la personalidad (opcional)
				String nuevaPerso = Util.introducirCadena("Nueva personalidad (deja vacío para no cambiar): ");
				if (!nuevaPerso.isBlank())
					a.setPersonalidad(nuevaPerso);

				// Modificación del estado de salud (opcional)
				try {
					String estadoStr = Util
							.introducirCadena("Nuevo estado (SANO, EN_TRATAMIENTO, CUARENTENA) o ENTER para omitir: ")
							.toUpperCase();

					if (!estadoStr.isBlank()) {
						a.setEstadoSalud(EstadoSalud.valueOf(estadoStr));
					}
				} catch (Exception e) {
					System.out.println("Estado no válido, se mantiene el anterior.");
				}

				break; // termina la búsqueda
			}
		}

		// Si se encontró el animal, guarda cambios
		if (encontrado) {

			// Guarda primero en fichero temporal (seguridad)
			if (guardarObjeto(lista, ficheroNuevo)) {

				// Reemplaza el fichero original
				if (ficheroOriginal.delete()) {
					ficheroNuevo.renameTo(ficheroOriginal);
					System.out.println("Animal modificado y fichero actualizado correctamente.");
				}
			}

		} else {
			System.out.println("No se encontró ningún animal con ese chip.");
		}
	}

	@SuppressWarnings("unchecked")
	private static void BajaAnimal() {
		// Ficheros del sistema
		File fAnimales = new File("animales.obj");
		File fPendientes = new File("pendientes.obj");
		File fAdoptantes = new File("adoptantes.obj");

		// Carga la lista de animales
		ArrayList<Animal> animales = leerObjeto(fAnimales);

		// Si no hay animales registrados
		if (animales.isEmpty()) {
			System.out.println("No hay animales registrados.");
			return;
		}

		// Solicita el chip del animal a eliminar
		String chip = Util.introducirCadena("Introduce el chip del animal a borrar: ");
		Animal aBorrar = null;

		// Busca el animal en la lista
		for (Animal a : animales) {
			if (a.getChip().equalsIgnoreCase(chip)) {
				aBorrar = a;
				break;
			}
		}

		// Si no se encuentra
		if (aBorrar == null) {
			System.out.println("No se encontró ningún animal con ese chip.");
			return;
		}

		// Elimina el animal y guarda el fichero actualizado
		animales.remove(aBorrar);
		guardarObjeto(animales, fAnimales);

		// --- Actualiza trámites pendientes ---
		if (fPendientes.exists()) {
			try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fPendientes))) {

				ArrayList<String> pendientes = (ArrayList<String>) ois.readObject();

				// Elimina cualquier trámite asociado a ese chip
				pendientes.removeIf(t -> t.endsWith(";" + chip));

				// Guarda pendientes actualizados
				try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fPendientes))) {
					oos.writeObject(pendientes);
				}

			} catch (Exception e) {
				System.out.println("Error actualizando pendientes.");
			}
		}

		// --- Actualiza animales adoptados por adoptantes ---
		if (fAdoptantes.exists()) {
			try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fAdoptantes))) {

				ArrayList<Adoptante> adoptantes = (ArrayList<Adoptante>) ois.readObject();

				// Elimina el animal de cualquier adoptante
				for (Adoptante ad : adoptantes) {
					if (ad.getAnimalesAdoptados() != null) {
						ad.getAnimalesAdoptados().remove(chip);
					}
				}

				// Guarda adoptantes actualizados
				try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fAdoptantes))) {
					oos.writeObject(adoptantes);
				}

			} catch (Exception e) {
				System.out.println("Error actualizando adoptantes.");
			}
		}

		System.out.println("Animal eliminado completamente del sistema.");
	}

	private static void menu() {
		System.out.println("======================================");
		System.out.println("            MENÚ PRINCIPAL            ");
		System.out.println("======================================");
		System.out.println(" 1️.  Alta de animal");
		System.out.println(" 2.️  Gestión de adoptantes y adopciones");
		System.out.println(" 3️.  Estadísticas y ocupación");
		System.out.println(" 4️.  Aceptar trámites pendientes");
		System.out.println(" 5️.  Ver adoptantes y adopciones pendientes");
		System.out.println(" 6️.  Modificar datos de un animal");
		System.out.println(" 7️.  Baja de animal");
		System.out.println(" 8.  Salir");
		System.out.println("======================================");

	}


}
