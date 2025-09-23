package SistemaBiblioteca;

public class Prestamo {
//Asociar Libro con Socio
private int fechaInicio, fechaFin;

public Prestamo (int fechaInicio, int fechaFin) {
	this.fechaInicio=fechaInicio;
	this.fechaFin=fechaFin;	
}

public int getFechaInicio() {
	return fechaInicio;
}

public void setFechaInicio(int fechaInicio) {
	this.fechaInicio = fechaInicio;
}

public int getFechaFin() {
	return fechaFin;
}

public void setFechaFin(int fechaFin) {
	this.fechaFin = fechaFin;
}

public void mostrarInfo() {
System.out.println("Fecha de inicio de préstamo: " + fechaInicio + "Fecha de fin de préstamo: " + fechaFin);	
}
}
