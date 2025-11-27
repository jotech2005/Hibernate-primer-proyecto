package org.example;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Crear Libro
        //crearLibro("La casa", "Pedro España", 1993);
        //crearLibro("La lancha de paco", "Pedro España", 1993);
        //crearLibro("La aventura", "Pedro España", 1993);

        // Leer Libros solo Titulo
        //listarLibrosSoloTitulos();

        // Leer Libro por Id
        //listarLibroPorId(1L);

        // Actualizar libro
        //actualizarLibro(2L, "Pedro Adventures");

        // Eliminar usuario
        //eliminarLibro(2L);

        // Cerrar SessionFactory
        HibernateUtil.shutdown();
    }
    // CREATE
    public static void crearLibro(String titulo, String autor, int año) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Libro libro = new Libro(titulo, autor, año);
            session.persist(libro);

            transaction.commit();
            System.out.println("Usuario creado: " + libro);
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    // READ TITULO
    public static void listarLibrosSoloTitulos() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<String> titulo = session.createQuery("SELECT titulo FROM Libro", String.class).list();
            System.out.println("\n=== Lista de Titulos ===");
            titulo.forEach(System.out::println);
        }
    }

    // READ TITULO
    public static void listarLibroPorId(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<Libro> libros = session.createQuery("FROM Libro", Libro.class).list();
            Libro libro = session.get(Libro.class, id);
            if (libro != null) {
                System.out.println("\n=== Caracteristicas del Libro ===");
                System.out.println(libro);



            }
        }
    }

    // UPDATE
    public static void actualizarLibro(Long id, String nuevoTitulo) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Libro libro = session.get(Libro.class, id);
            if (libro != null) {
                libro.setTitulo(nuevoTitulo);
                session.merge(libro);
                System.out.println("Usuario actualizado: " + libro);
            }

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    // DELETE
    public static void eliminarLibro(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Libro libro = session.get(Libro.class, id);
            if (libro != null) {
                session.remove(libro);
                System.out.println("Usuario eliminado con ID: " + id);
            }

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
}