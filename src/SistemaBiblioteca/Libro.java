package SistemaBiblioteca;

public class Libro {
private String titulo, autor;

public String getTitulo() {
	return titulo;
}
public void setTitulo(String titulo) {
	this.titulo = titulo;
}
public String getAutor() {
	return autor;
}
public void setAutor(String autor) {
	this.autor = autor;
}
public long getIsbn() {
	return isbn;
}
public void setIsbn(long isbn) {
	this.isbn = isbn;
}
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
