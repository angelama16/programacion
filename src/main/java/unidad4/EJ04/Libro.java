package unidad4.EJ04;

import java.util.ArrayList;

public class Libro {

	private final String titulo;
	private final ArrayList<Autor> autores;
	private float precio;
	private int stock;

	public Libro(String titulo, ArrayList<Autor> autores, float precio, int stock) {
		this.titulo = titulo;
		this.autores = (autores );
		this.precio = precio;
		this.stock = stock;
		
	public Libro(String titulo, ArrayList<Autor> autores, float precio) {
		this(titulo, autores, precio, 1);
	}
	}
}
