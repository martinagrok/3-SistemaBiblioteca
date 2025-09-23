package SistemaBiblioteca;

public class Socio {
private String nombre;
private int dni;

public Socio (String nombre, int dni) {
	this.nombre=nombre;
	this.dni=dni;
}

public void mostrarInfo() {
	System.out.println("Nombre del socio: " + nombre + "DNI: " + dni);
}



}
