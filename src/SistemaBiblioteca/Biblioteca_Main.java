package SistemaBiblioteca;

public class Biblioteca_Main {

	public static void main(String[] args) {
		
		Socio socio1 = new Socio ("Martina González", 40744540);
		
		Libro libro1 = new Libro("Sobrenatural", "Joe Dispensa", 256987745);
		
		Prestamo prestamo1 = new Prestamo(23092025, 30092025, socio1, libro1);
		
		socio1.mostrarInfo();
		libro1.mostrarInfo();
		prestamo1.mostrarInfo();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
