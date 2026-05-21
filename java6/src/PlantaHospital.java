public class PlantaHospital {
    private final String nomePlanta;
    private Paciente[][] camas;

    public PlantaHospital(String nomePlanta, int cuartos, int camasPorCuarto) {
        this.nomePlanta = nomePlanta;
        this.camas = new Paciente[cuartos][camasPorCuarto];
    }

    public String getNomePlanta() {
        return nomePlanta;
    }

    public void ingresarPaciente(int cuarto, int cama, Paciente p) throws CamaOcupadaException {
        if (cuarto < 0 || cuarto >= camas.length || cama < 0 || cama >= camas[0].length) {
            throw new IllegalArgumentException("A posición indicada (cuarto/cama) está fóra dos límites.");
        }
        if (camas[cuarto][cama] != null) {
            throw new CamaOcupadaException("A cama " + cama + " do cuarto " + cuarto + " xa está ocupada.");
        }
        camas[cuarto][cama] = p;
    }

    public String buscarPaciente(String sip) {
        for (int i = 0; i < camas.length; i++) {
            for (int j = 0; j < camas[i].length; j++) {
                if (camas[i][j] != null && camas[i][j].getSip().equals(sip)) {
                    return "O paciente está no cuarto " + i + ", cama " + j;
                }
            }
        }
        return "Paciente non atopado";
    }

    public boolean darAltaPaciente(String sip) {
        for (int i = 0; i < camas.length; i++) {
            for (int j = 0; j < camas[i].length; j++) {
                if (camas[i][j] != null && camas[i][j].getSip().equals(sip)) {
                    camas[i][j] = null;
                    return true;
                }
            }
        }
        return false;
    }

    public int contarCamasLibres() {
        int libres = 0;
        for (int i = 0; i < camas.length; i++) {
            for (int j = 0; j < camas[i].length; j++) {
                if (camas[i][j] == null) {
                    libres++;
                }
            }
        }
        return libres;
    }

    public void imprimirMapaPlanta() {
        for (int i = 0; i < camas.length; i++) {
            for (int j = 0; j < camas[i].length; j++) {
                if (camas[i][j] == null) {
                    System.out.print("[ L ] ");
                } else {
                    System.out.print("[ O ] ");
                }
            }
            System.out.println();
        }
    }
}