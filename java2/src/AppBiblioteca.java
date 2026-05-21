import java.util.ArrayList;
import java.util.Scanner;

public class AppBiblioteca {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca("Biblioteca Municipal");
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n--- " + biblioteca.getNome() + " ---");
            System.out.println("1. Engadir libro");
            System.out.println("2. Buscar libros dun autor");
            System.out.println("3. Prestar libro");
            System.out.println("4. Mostrar todo o catálogo");
            System.out.println("0. Saír");
            System.out.print("Selecciona unha opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1:
                        System.out.print("Introduce o ISBN: ");
                        String isbn = scanner.nextLine();
                        System.out.print("Introduce o título: ");
                        String titulo = scanner.nextLine();
                        System.out.print("Introduce o autor: ");
                        String autor = scanner.nextLine();

                        Libro novoLibro = new Libro(isbn, titulo, autor);
                        if (biblioteca.addLibro(novoLibro)) {
                            System.out.println("Libro engadido con éxito.");
                        } else {
                            System.out.println("Error: Xa existe un libro con ese ISBN.");
                        }
                        break;

                    case 2:
                        System.out.print("Introduce o nome do autor: ");
                        String autorBusca = scanner.nextLine();
                        ArrayList<Libro> atopados = biblioteca.buscarPorAutor(autorBusca);

                        if (atopados.isEmpty()) {
                            System.out.println("Non se atoparon libros para o autor indicado.");
                        } else {
                            for (Libro l : atopados) {
                                System.out.println(l.toString());
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Introduce o ISBN do libro a prestar: ");
                        String isbnPrestar = scanner.nextLine();

                        try {
                            biblioteca.prestarLibro(isbnPrestar);
                            System.out.println("Préstamo realizado con éxito.");
                        } catch (IllegalArgumentException | LibroPrestadoException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;

                    case 4:
                        ArrayList<Libro> catalogo = biblioteca.getCatalogo();
                        if (catalogo.isEmpty()) {
                            System.out.println("O catálogo está baleiro.");
                        } else {
                            for (Libro l : catalogo) {
                                System.out.println(l.toString());
                            }
                        }
                        break;

                    case 0:
                        System.out.println("Pechando o sistema...");
                        break;

                    default:
                        System.out.println("Opción incorrecta.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Por favor, introduce un número válido.");
            }
        }
        scanner.close();
    }
}