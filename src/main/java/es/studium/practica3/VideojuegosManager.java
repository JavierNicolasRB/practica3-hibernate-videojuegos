package es.studium.practica3;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/*
 * Métodos CRUD sobre la tabla videojuegos.
 */
public class VideojuegosManager
{
	// Una sola SessionFactory para todo el programa, porque es costosa de crear
	private static final SessionFactory sessionFactory = new Configuration()
			.addAnnotatedClass(Videojuegos.class).configure().buildSessionFactory();

	private static Session getSession()
	{
		return sessionFactory.openSession();
	}

	// CREATE: guarda un videojuego nuevo
	public static void crear(Videojuegos v)
	{
		Session session = getSession();
		Transaction tx = session.beginTransaction();
		session.persist(v);
		tx.commit();
		session.close();
		System.out.println("Insertado el videojuego con id: " + v.getIdVideojuego());
	}

	// READ: devuelve y muestra todos los videojuegos
	public static List<Videojuegos> leer()
	{
		Session session = getSession();
		// Consulta HQL: usa el nombre de la clase, no el de la tabla
		List<Videojuegos> lista = session.createQuery("FROM Videojuegos", Videojuegos.class).list();
		for (Videojuegos v : lista)
		{
			mostrar(v);
		}
		session.close();
		return lista;
	}

	// READ: devuelve un videojuego por su id, o null si no existe
	public static Videojuegos get(int idVideojuego)
	{
		Session session = getSession();
		Videojuegos v = session.get(Videojuegos.class, idVideojuego);
		session.close();
		return v;
	}

	// UPDATE: actualiza el videojuego que tenga el mismo id
	public static void actualizar(Videojuegos v)
	{
		Session session = getSession();
		Transaction tx = session.beginTransaction();
		session.merge(v);
		tx.commit();
		session.close();
		System.out.println("Actualizado el videojuego con id: " + v.getIdVideojuego());
	}

	// DELETE: borra el videojuego que tenga el mismo id
	public static void eliminar(Videojuegos v)
	{
		Session session = getSession();
		Transaction tx = session.beginTransaction();
		session.remove(v);
		tx.commit();
		session.close();
		System.out.println("Eliminado el videojuego con id: " + v.getIdVideojuego());
	}

	// Muestra por consola los datos de un videojuego
	public static void mostrar(Videojuegos v)
	{
		System.out.println(v.getIdVideojuego() + " - " + v.getTitulo() + " - " + v.getPlataforma()
				+ " - " + v.getPrecio() + " euros");
	}

	// Libera las conexiones al terminar el programa
	public static void cerrar()
	{
		sessionFactory.close();
	}
}
