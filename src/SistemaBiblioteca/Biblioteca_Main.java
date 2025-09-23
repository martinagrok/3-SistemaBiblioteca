package SistemaBiblioteca;

import java.time.LocalDate;

public class Biblioteca_Main {

	public static void main(String[] args) {
		
		Socio socio1 = new Socio ("Martina González", 40744540);
		
		Libro libro1 = new Libro("Sobrenatural", "Joe Dispensa", 256987745);
		
		Prestamo prestamo1 = new Prestamo(LocalDate.of(2025,9,23), LocalDate.of(2025, 9, 30), socio1, libro1);
		
		socio1.mostrarInfo();
		libro1.mostrarInfo();
		prestamo1.mostrarInfo();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
