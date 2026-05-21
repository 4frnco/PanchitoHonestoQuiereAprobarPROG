import java.util.Scanner;

public class XestorHospital {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PlantaHospital planta = null;
        int opcion = -1;

        while (opcion != 6) {
            System.out.println("\n--- Xestión Hospitalaria ---");
            System.out.println("1. Crear a planta");
            System.out.println("2. Ingresar un paciente");
            System.out.println("3. Buscar a situación dun paciente polo seu SIP");
            System.out.println("4. Dar de alta a un paciente");
            System.out.println("5. Ver mapa de ocupación e camas libres");
            System.out.println("6. Saír");
            System.out.print("Elixe unha opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1:
                        System.out.print("Introduce o nome da planta: ");
                        String nome = scanner.nextLine();
                        System.out.print("Introduce o número de cuartos: ");
                        int cuartos = Integer.parseInt(scanner.nextLine());
                        System.out.print("Introduce o número de camas por cuarto: ");
                        int camas = Integer.parseInt(scanner.nextLine());

                        planta = new PlantaHospital(nome, cuartos, camas);
                        System.out.println("Planta creada correctamente.");
                        break;

                    case 2:
                        if (planta == null) {
                            System.out.println("Primeiro debes crear a planta.");
                            break;
                        }
                        System.out.print("Introduce o SIP: ");
                        String sip = scanner.nextLine();
                        System.out.print("Introduce o nome do paciente: ");
                        String nomePaciente = scanner.nextLine();
                        System.out.print("Introduce a patoloxía: ");
                        String patoloxia = scanner.nextLine();
                        System.out.print("Introduce o grao de urxencia (1-3): ");
                        int urxencia = Integer.parseInt(scanner.nextLine());

                        try {
                            Paciente p = new Paciente(sip, nomePaciente, patoloxia, urxencia);
                            System.out.print("Introduce o número de cuarto (índice dende 0): ");
                            int cuarto = Integer.parseInt(scanner.nextLine());
                            System.out.print("Introduce o número de cama (índice dende 0): ");
                            int cama = Integer.parseInt(scanner.nextLine());

                            planta.ingresarPaciente(cuarto, cama, p);
                            System.out.println("Paciente ingresado correctamente.");
                        } catch (IllegalArgumentException | CamaOcupadaException e) {
                            System.out.println("Erro: " + e.getMessage());
                        }
                        break;

                    case 3:
                        if (planta == null) {
                            System.out.println("Primeiro debes crear a planta.");
                            break;
                        }
                        System.out.print("Introduce o SIP do paciente a buscar: ");
                        String sipBusca = scanner.nextLine();
                        System.out.println(planta.buscarPaciente(sipBusca));
                        break;

                    case 4:
                        if (planta == null) {
                            System.out.println("Primeiro debes crear a planta.");
                            break;
                        }
                        System.out.print("Introduce o SIP do paciente para dar de alta: ");
                        String sipAlta = scanner.nextLine();
                        if (planta.darAltaPaciente(sipAlta)) {
                            System.out.println("O paciente foi dado de alta correctamente.");
                        } else {
                            System.out.println("Non se atopou ningún paciente con ese SIP.");
                        }
                        break;

                    case 5:
                        if (planta == null) {
                            System.out.println("Primeiro debes crear a planta.");
                            break;
                        }
                        System.out.println("\n--- Mapa da " + planta.getNomePlanta() + " ---");
                        System.out.println("Camas libres totais: " + planta.contarCamasLibres());
                        planta.imprimirMapaPlanta();
                        break;

                    case 6:
                        System.out.println("Saíndo do xestor hospitalario...");
                        break;

                    default:
                        System.out.println("Opción non válida. Téntao de novo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Por favor, introduce un valor numérico válido.");
            }
        }
        scanner.close();
    }
}