package SistemaBiblioteca;

public class Socio {
private String nombre;

public Socio (String nombre, int dni) {
	this.nombre=nombre;
	this.dni=dni;
}

//GETTERS Y SETTERS
public String getNombre() {
	return nombre;
}

public void setNombre(String nombre) {
	this.nombre = nombre;
}

public int getDni() {
	return dni;
}

public void setDni(int dni) {
	this.dni = dni;
}

private int dni;



public void mostrarInfo() {
	System.out.println("Nombre del socio: " + nombre + " DNI: " + dni);
}



}
