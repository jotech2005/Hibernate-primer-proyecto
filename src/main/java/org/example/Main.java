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

        menu(); // Llamada al menú

        // Cerrar SessionFactory
        HibernateUtil.shutdown();
    }
    //menu
    private static void menu() {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("\n===== MENÚ LIBROS (HIBERNATE) =====");
            System.out.println("1. Crear libro");
            System.out.println("2. Listar títulos");
            System.out.println("3. Buscar libro por ID");
            System.out.println("4. Actualizar título");
            System.out.println("5. Eliminar libro");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opción: ");

            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {

                case 1 -> {
                    System.out.print("Título: ");
                    String titulo = sc.nextLine();

                    System.out.print("Autor: ");
                    String autor = sc.nextLine();

                    System.out.print("Año: ");
                    int año = sc.nextInt();

                    crearLibro(titulo, autor, año);
                }

                case 2 -> {
                    listarLibrosSoloTitulos();
                }

                case 3 -> {
                    System.out.print("Introduce ID: ");
                    Long id = sc.nextLong();
                    listarLibroPorId(id);
                }

                case 4 -> {
                    System.out.print("Introduce ID del libro: ");
                    Long id = sc.nextLong();
                    sc.nextLine();

                    System.out.print("Nuevo título: ");
                    String nuevoTitulo = sc.nextLine();

                    actualizarLibro(id, nuevoTitulo);
                }

                case 5 -> {
                    System.out.print("Introduce ID del libro a eliminar: ");
                    Long id = sc.nextLong();
                    eliminarLibro(id);
                }

                case 0 -> {
                    System.out.println("Saliendo del programa...");
                }

                default -> System.out.println("Opción inválida, prueba otra vez.");
            }

        } while (opcion != 0);

        sc.close();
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