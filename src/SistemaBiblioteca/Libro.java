package SistemaBiblioteca;

public class Libro {
private String titulo, autor;
private long isbn;

public Libro (String titulo, String autor, long isbn) {
	this.titulo=titulo;
	this.autor=autor;
	this.isbn=isbn;
}
 public void mostrarInfo() {
	 System.out.println("Título: " + titulo + "Autor: " + autor + "ISBN: " + isbn);
 }
}
