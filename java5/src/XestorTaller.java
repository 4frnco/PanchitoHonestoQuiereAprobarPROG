import java.util.ArrayList;
import java.util.Scanner;

public class XestorTaller {
    private final String nomeTaller;
    private ArrayList<ZonaReparacion> zonas;

    public XestorTaller(String nomeTaller) {
        this.nomeTaller = nomeTaller;
        this.zonas = new ArrayList<>();
    }

    public int buscarZona(String nomeZona) {
        for (int i = 0; i < zonas.size(); i++) {
            if (zonas.get(i).getNome().equals(nomeZona)) {
                return i;
            }
        }
        return -1;
    }

    public void mostrarZonas() {
        if (zonas.isEmpty()) {
            System.out.println("Non hai zonas rexistradas.");
        } else {
            for (ZonaReparacion z : zonas) {
                System.out.println(z.toString());
            }
        }
    }

    public void executarMenu() {
        Scanner scanner = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n--- Xestión " + nomeTaller + " ---");
            System.out.println("1. Crear Zona de reparación");
            System.out.println("2. Rexistrar Vehículo");
            System.out.println("3. Dar de baixa Vehículo");
            System.out.println("4. Cambiar estado dun vehículo");
            System.out.println("5. Listar os vehículos dunha zona específica");
            System.out.println("6. Mostrar zonas");
            System.out.println("0. Saír");
            System.out.print("Elixe unha opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1:
                        System.out.print("Nome da zona: ");
                        String nomeZona = scanner.nextLine();
                        System.out.print("Capacidade máxima: ");
                        int capacidade = Integer.parseInt(scanner.nextLine());
                        zonas.add(new ZonaReparacion(nomeZona, capacidade));
                        break;

                    case 2:
                        System.out.print("Nome da zona de destino: ");
                        int indiceZona = buscarZona(scanner.nextLine());
                        if (indiceZona != -1) {
                            System.out.print("Matrícula: ");
                            String matricula = scanner.nextLine();
                            System.out.print("Marca: ");
                            String marca = scanner.nextLine();
                            System.out.print("Modelo: ");
                            String modelo = scanner.nextLine();

                            int res = zonas.get(indiceZona).addVehiculo(new Vehiculo(matricula, marca, modelo));
                            if (res == -1) System.out.println("O vehículo xa existe.");
                            else if (res == -2) System.out.println("A zona está chea.");
                            else System.out.println("Vehículo rexistrado na posición " + res);
                        } else {
                            System.out.println("A zona non existe.");
                        }
                        break;

                    case 3:
                        System.out.print("Nome da zona: ");
                        int indZonaBaixa = buscarZona(scanner.nextLine());
                        if (indZonaBaixa != -1) {
                            System.out.print("Matrícula: ");
                            if (zonas.get(indZonaBaixa).eliminarVehiculo(scanner.nextLine())) {
                                System.out.println("Vehículo dado de baixa.");
                            } else {
                                System.out.println("O vehículo non foi atopado.");
                            }
                        } else {
                            System.out.println("A zona non existe.");
                        }
                        break;

                    case 4:
                        System.out.print("Nome da zona: ");
                        int indZonaEstado = buscarZona(scanner.nextLine());
                        if (indZonaEstado != -1) {
                            System.out.print("Matrícula: ");
                            String mat = scanner.nextLine();
                            System.out.print("Novo estado (pendente/en_reparacion/rematado): ");
                            String estado = scanner.nextLine();
                            try {
                                zonas.get(indZonaEstado).cambiarEstadoVehiculo(mat, estado);
                                System.out.println("Estado actualizado.");
                            } catch (VehiculoNonExisteException | IllegalArgumentException e) {
                                System.out.println("Erro: " + e.getMessage());
                            }
                        } else {
                            System.out.println("A zona non existe.");
                        }
                        break;

                    case 5:
                        System.out.print("Nome da zona: ");
                        int indZonaLista = buscarZona(scanner.nextLine());
                        if (indZonaLista != -1) {
                            ArrayList<Vehiculo> lista = zonas.get(indZonaLista).getListaVehiculos();
                            if (lista.isEmpty()) {
                                System.out.println("A zona non ten vehículos.");
                            } else {
                                for (Vehiculo v : lista) {
                                    System.out.println(v.toString());
                                }
                            }
                        } else {
                            System.out.println("A zona non existe.");
                        }
                        break;

                    case 6:
                        mostrarZonas();
                        break;

                    case 0:
                        break;

                    default:
                        System.out.println("Opción non válida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Introduce un número válido.");
            }
        }
        scanner.close();
    }

    public static void main(String[] args) {
        XestorTaller taller = new XestorTaller("Taller Mecánico Principal");
        taller.executarMenu();
    }
}