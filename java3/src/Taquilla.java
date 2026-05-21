import java.util.Scanner;

public class Taquilla {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SalaTeatro sala = null;
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n--- Menú Taquilla ---");
            System.out.println("1. Crear a sala");
            System.out.println("2. Reservar butaca");
            System.out.println("3. Mostrar butacas libres");
            System.out.println("4. Imprimir mapa da sala");
            System.out.println("0. Saír");
            System.out.print("Selecciona unha opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1:
                        System.out.print("Introduce o nome da obra: ");
                        String obra = scanner.nextLine();
                        System.out.print("Introduce o número de filas: ");
                        int filas = Integer.parseInt(scanner.nextLine());
                        System.out.print("Introduce o número de columnas: ");
                        int columnas = Integer.parseInt(scanner.nextLine());

                        sala = new SalaTeatro(obra, filas, columnas);
                        System.out.println("Sala creada con éxito.");
                        break;

                    case 2:
                        if (sala == null) {
                            System.out.println("Error: Primeiro debes crear a sala.");
                            break;
                        }

                        System.out.print("Introduce a fila (comezando dende 0): ");
                        int fila = Integer.parseInt(scanner.nextLine());
                        System.out.print("Introduce a columna (comezando dende 0): ");
                        int columna = Integer.parseInt(scanner.nextLine());

                        System.out.print("Introduce o DNI do espectador: ");
                        String dni = scanner.nextLine();
                        System.out.print("Introduce o nome do espectador: ");
                        String nome = scanner.nextLine();

                        Espectador espectador = new Espectador(dni, nome);

                        try {
                            sala.reservarButaca(fila, columna, espectador);
                            System.out.println("Butaca reservada con éxito para " + nome + ".");
                        } catch (IllegalArgumentException | AsientoOcupadoException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;

                    case 3:
                        if (sala == null) {
                            System.out.println("Error: Primeiro debes crear a sala.");
                            break;
                        }
                        System.out.println("Número de butacas libres: " + sala.butacasLibres());
                        break;

                    case 4:
                        if (sala == null) {
                            System.out.println("Error: Primeiro debes crear a sala.");
                            break;
                        }
                        System.out.println("Mapa da sala - Obra: " + sala.getObra());
                        sala.imprimirMapa();
                        break;

                    case 0:
                        System.out.println("Pechando o sistema de taquilla...");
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