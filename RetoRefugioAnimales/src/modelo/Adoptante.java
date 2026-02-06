package modelo;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class Adoptante implements Serializable {
	private static final long serialVersionUID = 1L;

	private String dni;
	private String nombre;
	private String apellido;
	private LocalDate fechaNacimiento;
	private Map<String, Animal> animalesAdoptados;

	public Adoptante(String dni, String nombre, String apellido, LocalDate fechaNacimiento,
			Map<String, Animal> animalesAdoptados) {
		this.dni = dni;
		this.nombre = nombre;
		this.apellido = apellido;
		this.fechaNacimiento = fechaNacimiento;
		this.animalesAdoptados = animalesAdoptados != null ? animalesAdoptados : new HashMap<>();
	}

	// Getters y setters
	public String getDni() {
		return dni;
	}

	public String getNombre() {
		return nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}

	public Map<String, Animal> getAnimalesAdoptados() {
		return animalesAdoptados;
	}

	public void setAnimalesAdoptados(Map<String, Animal> animalesAdoptados) {
		this.animalesAdoptados = animalesAdoptados;
	}

	public void visualizar() {
		System.out.println("DNI: " + dni);
		System.out.println("Nombre: " + nombre + " " + apellido);
		System.out.println("Fecha nacimiento: " + fechaNacimiento);
		System.out.println("Animales adoptados: " + animalesAdoptados.keySet());
	}
}
