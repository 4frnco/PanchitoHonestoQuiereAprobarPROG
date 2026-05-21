import java.util.ArrayList;
import java.util.Scanner;

public class MantenementoCentro {
    private final String nomeCentro;
    private ArrayList<Aula> aulas;

    public MantenementoCentro(String nomeCentro) {
        this.nomeCentro = nomeCentro;
        this.aulas = new ArrayList<>();
    }

    public String getNome() {
        return nomeCentro;
    }

    public ArrayList<Aula> getAulas() {
        return aulas;
    }

    public int buscarAula(String nomeAula) {
        for (int i = 0; i < aulas.size(); i++) {
            if (aulas.get(i).getNome().equals(nomeAula)) {
                return i;
            }
        }
        return -1;
    }

    public void mostrarAulas() {
        if (aulas.isEmpty()) {
            System.out.println("Non hai aulas rexistradas no centro.");
        } else {
            System.out.println("Aulas do centro " + nomeCentro + ":");
            for (Aula aula : aulas) {
                System.out.println("   " + aula.toString());
            }
        }
    }

    public void crearAula(Scanner scanner) {
        System.out.print("Introduce o nome da aula: ");
        String nome = scanner.nextLine();
        if (buscarAula(nome) != -1) {
            System.out.println("Error: A aula xa existe.");
            return;
        }

        try {
            System.out.print("Introduce o número máximo de equipos: ");
            int maxEquipos = Integer.parseInt(scanner.nextLine());
            if (maxEquipos <= 0) {
                System.out.println("Error: O número máximo debe ser positivo.");
                return;
            }
            Aula novaAula = new Aula(nome, maxEquipos);
            aulas.add(novaAula);
            System.out.println("Aula '" + nome + "' creada con éxito.");
        } catch (NumberFormatException e) {
            System.out.println("Error: Debes introducir un número válido.");
        }
    }

    public void crearEquipo(Scanner scanner) {
        System.out.print("Introduce o nome da aula onde asignar o equipo: ");
        String nomeAula = scanner.nextLine();
        int indiceAula = buscarAula(nomeAula);

        if (indiceAula == -1) {
            System.out.println("Error: A aula non existe.");
            return;
        }

        Aula aula = aulas.get(indiceAula);

        System.out.print("Introduce o código do equipo: ");
        String codigo = scanner.nextLine();
        System.out.print("Introduce o procesador: ");
        String procesador = scanner.nextLine();

        try {
            System.out.print("Introduce a RAM en GB: ");
            int ram = Integer.parseInt(scanner.nextLine());
            System.out.print("Introduce a capacidade do disco en GB: ");
            int disco = Integer.parseInt(scanner.nextLine());

            Equipo novoEquipo = new Equipo(codigo, procesador, ram, disco);
            int resultado = aula.addEquipo(novoEquipo);

            if (resultado == -1) {
                System.out.println("Error: Xa existe un equipo con ese código nesta aula.");
            } else if (resultado == -2) {
                System.out.println("Error: A aula xa acadou o número máximo de equipos.");
            } else {
                System.out.println("Equipo engadido na posición " + resultado + " da aula " + nomeAula + ".");
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro: RAM e Disco deben ser valores numéricos.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public void eliminarEquipo(Scanner scanner) {
        System.out.print("Introduce o nome da aula: ");
        String nomeAula = scanner.nextLine();
        int indiceAula = buscarAula(nomeAula);

        if (indiceAula == -1) {
            System.out.println("Error: A aula non existe.");
            return;
        }

        Aula aula = aulas.get(indiceAula);
        System.out.print("Introduce o código do equipo a eliminar: ");
        String codigo = scanner.nextLine();

        if (aula.eliminarEquipo(codigo)) {
            System.out.println("Equipo " + codigo + " eliminado con éxito.");
        } else {
            System.out.println("Error: O equipo non existe na aula indicada.");
        }
    }

    public void cambiarEstado(Scanner scanner) {
        System.out.print("Introduce o nome da aula: ");
        String nomeAula = scanner.nextLine();
        int indiceAula = buscarAula(nomeAula);

        if (indiceAula == -1) {
            System.out.println("Error: A aula non existe.");
            return;
        }

        Aula aula = aulas.get(indiceAula);
        System.out.print("Introduce o código do equipo: ");
        String codigo = scanner.nextLine();
        System.out.print("Introduce o novo estado (operativo/avariado/mantemento): ");
        String novoEstado = scanner.nextLine();

        try {
            aula.cambiarEstadoEquipo(codigo, novoEstado);
            System.out.println("Estado modificado con éxito.");
        } catch (EquipoNonExisteException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void importarEquipos(Scanner scanner) {
        System.out.print("Introduce o nome da aula para ver os seus equipos: ");
        String nomeAula = scanner.nextLine();
        int indiceAula = buscarAula(nomeAula);

        if (indiceAula == -1) {
            System.out.println("Error: A aula non existe.");
            return;
        }

        Aula aula = aulas.get(indiceAula);
        ArrayList<Equipo> equipos = aula.getListaEquipos();

        if (equipos.isEmpty()) {
            System.out.println("A aula '" + nomeAula + "' non ten equipos rexistrados.");
        } else {
            System.out.println("Equipos na aula '" + nomeAula + "':");
            for (Equipo equipo : equipos) {
                System.out.println("   " + equipo.toString());
            }
        }
    }

    public void executarMenu() {
        Scanner scanner = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n--- Xestión " + getNome() + " ---");
            System.out.println("1. Crear Aula");
            System.out.println("2. Crear equipo");
            System.out.println("3. Eliminar equipo");
            System.out.println("4. Cambiar estado dun equipo");
            System.out.println("5. Importar os equipos dunha aula");
            System.out.println("6. Mostrar todas as aulas");
            System.out.println("0. Saír");

            try {
                System.out.print("Selecciona unha opción: ");
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1:
                        crearAula(scanner);
                        break;
                    case 2:
                        crearEquipo(scanner);
                        break;
                    case 3:
                        eliminarEquipo(scanner);
                        break;
                    case 4:
                        cambiarEstado(scanner);
                        break;
                    case 5:
                        importarEquipos(scanner);
                        break;
                    case 6:
                        mostrarAulas();
                        break;
                    case 0:
                        System.out.println("Saíndo do programa...");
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

    public static void main(String[] args) {
        MantenementoCentro centro = new MantenementoCentro("Daniel Castelao - DAM");

        Aula aula1 = new Aula("Informatica 1", 3);
        Aula aula2 = new Aula("Informatica 2", 2);
        centro.getAulas().add(aula1);
        centro.getAulas().add(aula2);

        Equipo eq1 = new Equipo("PC01", "AMD RYZEN 7", 16, 512);
        Equipo eq2 = new Equipo("PC02", "INTEL i5", 8, 256);
        Equipo eq3 = new Equipo("PC03", "INTEL i7", 32, 1000);

        aula1.addEquipo(eq1);
        aula1.addEquipo(eq2);
        aula1.addEquipo(eq3);

        centro.executarMenu();
    }


}