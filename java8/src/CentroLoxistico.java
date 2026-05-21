import java.util.ArrayList;
import java.util.Scanner;

public class CentroLoxistico {
    private ArrayList<CamionReparto> frotaCamions;

    public CentroLoxistico() {
        this.frotaCamions = new ArrayList<>();
    }

    public void executarMenu() {
        Scanner scanner = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n--- Xestión Loxística ---");
            System.out.println("1. Dar de alta camión");
            System.out.println("2. Cargar paquete");
            System.out.println("3. Descargar paquete");
            System.out.println("4. Rexistrar entrega");
            System.out.println("5. Mostrar frota");
            System.out.println("0. Saír");
            System.out.print("Elixe opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
                switch (opcion) {
                    case 1:
                        System.out.print("Matrícula: ");
                        String mat = scanner.nextLine();
                        System.out.print("Peso máximo: ");
                        double pesoMax = Double.parseDouble(scanner.nextLine());
                        frotaCamions.add(new CamionReparto(mat, pesoMax));
                        System.out.println("Camión engadido.");
                        break;

                    case 2:
                        System.out.print("Matrícula camión: ");
                        String matCamion = scanner.nextLine();
                        CamionReparto camion = buscarCamion(matCamion);
                        if (camion != null) {
                            System.out.print("Código rastrexo: ");
                            String cod = scanner.nextLine();
                            System.out.print("Destinatario: ");
                            String dest = scanner.nextLine();
                            System.out.print("Peso: ");
                            double peso = Double.parseDouble(scanner.nextLine());

                            int res = camion.addPaquete(new Paquete(cod, dest, peso));
                            if (res == -1) System.out.println("Paquete xa cargado.");
                            else if (res == -2) System.out.println("Exceso de peso.");
                            else System.out.println("Paquete cargado.");
                        } else {
                            System.out.println("Camión non atopado.");
                        }
                        break;

                    case 3:
                        System.out.print("Matrícula camión: ");
                        CamionReparto cDesc = buscarCamion(scanner.nextLine());
                        if (cDesc != null) {
                            System.out.print("Código rastrexo: ");
                            if (cDesc.descargarPaquete(scanner.nextLine())) System.out.println("Paquete descargado.");
                            else System.out.println("Paquete non atopado.");
                        }
                        break;

                    case 4:
                        System.out.print("Matrícula camión: ");
                        CamionReparto cEntr = buscarCamion(scanner.nextLine());
                        if (cEntr != null) {
                            System.out.print("Código rastrexo: ");
                            try {
                                cEntr.marcarComoEntregado(scanner.nextLine());
                                System.out.println("Entrega rexistrada.");
                            } catch (PaqueteExtraviadoException e) {
                                System.out.println("Erro: " + e.getMessage());
                            }
                        }
                        break;

                    case 5:
                        for (CamionReparto c : frotaCamions) {
                            System.out.println("Camión " + c.getMatriculaCamion() + " | Ocupación: " + c.getPesoActual() + "/" + c.getPesoMaximoSoportado() + "kg");
                        }
                        break;
                }
            } catch (Exception e) {
                System.out.println("Erro na entrada de datos.");
            }
        }
        scanner.close();
    }

    private CamionReparto buscarCamion(String matricula) {
        for (CamionReparto c : frotaCamions) {
            if (c.getMatriculaCamion().equals(matricula)) return c;
        }
        return null;
    }

    public static void main(String[] args) {
        new CentroLoxistico().executarMenu();
    }
}