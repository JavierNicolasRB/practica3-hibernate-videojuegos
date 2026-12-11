package es.studium.practica3;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/*
 * POJO mapeado con anotaciones a la tabla videojuegos.
 */
@Entity
@Table(name = "videojuegos")
public class Videojuegos
{
	// Clave primaria autoincremental
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idVideojuego")
	private int idVideojuego;

	@Column(name = "titulo", length = 100)
	private String titulo;

	@Column(name = "plataforma", length = 50)
	private String plataforma;

	@Column(name = "precio")
	private double precio;

	// Constructor por defecto, obligatorio para Hibernate
	public Videojuegos()
	{
		this.idVideojuego = 0;
		this.titulo = "";
		this.plataforma = "";
		this.precio = 0.0;
	}

	// Sin id, para crear: lo genera la base de datos
	public Videojuegos(String titulo, String plataforma, double precio)
	{
		this.idVideojuego = 0;
		this.titulo = titulo;
		this.plataforma = plataforma;
		this.precio = precio;
	}

	// Con todos los atributos, para actualizar
	public Videojuegos(int idVideojuego, String titulo, String plataforma, double precio)
	{
		this.idVideojuego = idVideojuego;
		this.titulo = titulo;
		this.plataforma = plataforma;
		this.precio = precio;
	}

	// Solo con el id, para eliminar
	public Videojuegos(int idVideojuego)
	{
		this.idVideojuego = idVideojuego;
	}

	public int getIdVideojuego()
	{
		return idVideojuego;
	}

	public void setIdVideojuego(int idVideojuego)
	{
		this.idVideojuego = idVideojuego;
	}

	public String getTitulo()
	{
		return titulo;
	}

	public void setTitulo(String titulo)
	{
		this.titulo = titulo;
	}

	public String getPlataforma()
	{
		return plataforma;
	}

	public void setPlataforma(String plataforma)
	{
		this.plataforma = plataforma;
	}

	public double getPrecio()
	{
		return precio;
	}

	public void setPrecio(double precio)
	{
		this.precio = precio;
	}
}
