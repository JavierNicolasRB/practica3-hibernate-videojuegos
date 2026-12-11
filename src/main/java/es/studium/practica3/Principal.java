package es.studium.practica3;

/*
 * Prueba todos los métodos de VideojuegosManager.
 */
public class Principal
{
	public static void main(String[] args)
	{
		// CREATE: dos videojuegos nuevos
		Videojuegos juego1 = new Videojuegos("The Legend of Zelda", "Nintendo Switch", 59.95);
		Videojuegos juego2 = new Videojuegos("God of War", "PlayStation 5", 69.95);
		VideojuegosManager.crear(juego1);
		VideojuegosManager.crear(juego2);

		// READ: todos
		VideojuegosManager.leer();

		// READ: uno por su id
		VideojuegosManager.mostrar(VideojuegosManager.get(juego1.getIdVideojuego()));

		// UPDATE: ponemos el precio del primero a 99.99 euros
		Videojuegos modificado = new Videojuegos(juego1.getIdVideojuego(), juego1.getTitulo(),
				juego1.getPlataforma(), 99.99);
		VideojuegosManager.actualizar(modificado);
		VideojuegosManager.leer();

		// DELETE: borramos el segundo
		VideojuegosManager.eliminar(new Videojuegos(juego2.getIdVideojuego()));
		VideojuegosManager.leer();

		VideojuegosManager.cerrar();
	}
}
