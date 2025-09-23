package SistemaBiblioteca;
import java.time.LocalDate;
public class Prestamo {
//Asociar Libro con Socio
private LocalDate fechaInicio, fechaFin;
private Socio socio;
private Libro libro;

public Prestamo (LocalDate fechaInicio, LocalDate fechaFin, Socio socio, Libro libro) {
	this.fechaInicio=fechaInicio;
	this.fechaFin=fechaFin;	
	this.socio=socio;
	this.libro=libro;
}

public LocalDate getFechaInicio() {
	return fechaInicio;
}

public void setFechaInicio(LocalDate fechaInicio) {
	this.fechaInicio = fechaInicio;
}

public LocalDate getFechaFin() {
	return fechaFin;
}

public void setFechaFin(LocalDate fechaFin) {
	this.fechaFin = fechaFin;
}

public void mostrarInfo() {
System.out.println( "Fecha de inicio de préstamo: " + fechaInicio + " Fecha de fin de préstamo: " + fechaFin);	
}
}
