import java.util.ArrayList;
import java.util.Scanner;

public class SoftwareManager {
    private final String empresa;
    private ArrayList<Proxecto> proxectos;

    public SoftwareManager(String empresa) {
        this.empresa = empresa;
        this.proxectos = new ArrayList<>();
    }

    public int buscarProxecto(String nomeProxecto) {
        for (int i = 0; i < proxectos.size(); i++) {
            if (proxectos.get(i).getNomeProxecto().equals(nomeProxecto)) {
                return i;
            }
        }
        return -1;
    }

    public void executarMenu() {
        Scanner scanner = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n--- Xestión Software: " + empresa + " ---");
            System.out.println("1. Crear Proxecto");
            System.out.println("2. Asignar Desenvolvedor a un proxecto");
            System.out.println("3. Expulsar Desenvolvedor dun proxecto");
            System.out.println("4. Ascender Desenvolvedor");
            System.out.println("5. Filtrar desenvolvedores por especialidade");
            System.out.println("6. Mostrar tódolos proxectos e o seu persoal");
            System.out.println("0. Saír");
            System.out.print("Elixe unha opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1:
                        System.out.print("Nome do proxecto: ");
                        String nome = scanner.nextLine();
                        if (buscarProxecto(nome) != -1) {
                            System.out.println("Erro: O proxecto xa existe.");
                            break;
                        }
                        System.out.print("Número máximo de programadores: ");
                        int max = Integer.parseInt(scanner.nextLine());
                        proxectos.add(new Proxecto(nome, max));
                        System.out.println("Proxecto creado con éxito.");
                        break;

                    case 2:
                        System.out.print("Nome do proxecto de destino: ");
                        int indiceProxecto = buscarProxecto(scanner.nextLine());
                        if (indiceProxecto != -1) {
                            System.out.print("ID do empregado: ");
                            String id = scanner.nextLine();
                            System.out.print("Nome: ");
                            String nomeDev = scanner.nextLine();
                            System.out.print("Especialidade (Frontend/Backend/Fullstack): ");
                            String especialidade = scanner.nextLine();

                            try {
                                Desenvolvedor dev = new Desenvolvedor(id, nomeDev, especialidade);
                                int resultado = proxectos.get(indiceProxecto).addDesenvolvedor(dev);

                                if (resultado == -1) System.out.println("O desenvolvedor xa está asignado a este proxecto.");
                                else if (resultado == -2) System.out.println("O proxecto xa está completo.");
                                else System.out.println("Desenvolvedor asignado na posición " + resultado);

                            } catch (IllegalArgumentException e) {
                                System.out.println("Erro: " + e.getMessage());
                            }
                        } else {
                            System.out.println("O proxecto non existe.");
                        }
                        break;

                    case 3:
                        System.out.print("Nome do proxecto: ");
                        int indProxExp = buscarProxecto(scanner.nextLine());
                        if (indProxExp != -1) {
                            System.out.print("ID do empregado a expulsar: ");
                            String idExp = scanner.nextLine();
                            if (proxectos.get(indProxExp).eliminarDesenvolvedor(idExp)) {
                                System.out.println("Desenvolvedor expulsado con éxito.");
                            } else {
                                System.out.println("Non se atopou o desenvolvedor indicado.");
                            }
                        } else {
                            System.out.println("O proxecto non existe.");
                        }
                        break;

                    case 4:
                        System.out.print("Nome do proxecto: ");
                        int indProxAsc = buscarProxecto(scanner.nextLine());
                        if (indProxAsc != -1) {
                            System.out.print("ID do empregado a ascender: ");
                            String idAsc = scanner.nextLine();
                            System.out.print("Novo Seniority (Junior/Mid/Senior): ");
                            String novoSen = scanner.nextLine();

                            try {
                                proxectos.get(indProxAsc).ascenderDesenvolvedor(idAsc, novoSen);
                                System.out.println("Desenvolvedor ascendido con éxito.");
                            } catch (DesenvolvedorNonExisteException | IllegalArgumentException e) {
                                System.out.println("Erro: " + e.getMessage());
                            }
                        } else {
                            System.out.println("O proxecto non existe.");
                        }
                        break;

                    case 5:
                        System.out.print("Nome do proxecto: ");
                        int indProxFil = buscarProxecto(scanner.nextLine());
                        if (indProxFil != -1) {
                            System.out.print("Especialidade a buscar (Frontend/Backend/Fullstack): ");
                            String esp = scanner.nextLine();
                            ArrayList<Desenvolvedor> filtrados = proxectos.get(indProxFil).listarPorEspecialidade(esp);

                            if (filtrados.isEmpty()) {
                                System.out.println("Non hai desenvolvedores con esa especialidade.");
                            } else {
                                System.out.println("--- Desenvolvedores de " + esp + " ---");
                                for (Desenvolvedor d : filtrados) {
                                    System.out.println(d.toString());
                                }
                            }
                        } else {
                            System.out.println("O proxecto non existe.");
                        }
                        break;

                    case 6:
                        if (proxectos.isEmpty()) {
                            System.out.println("Non hai proxectos rexistrados.");
                        } else {
                            for (Proxecto p : proxectos) {
                                System.out.println("\nProxecto: " + p.getNomeProxecto() + " (" + p.getEquipoActivo().size() + "/" + p.getMaxProgramadores() + " programadores)");
                                for (Desenvolvedor d : p.getEquipoActivo()) {
                                    System.out.println("   " + d.toString());
                                }
                            }
                        }
                        break;

                    case 0:
                        System.out.println("Saíndo do xestor...");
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
        SoftwareManager sm = new SoftwareManager("Tech Solutions Galiza");
        sm.executarMenu();
    }
}