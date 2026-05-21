public class SalaTeatro {
    private String obra;
    private Espectador[][] butacas;

    public SalaTeatro(String obra, int filas, int columnas) {
        this.obra = obra;
        this.butacas = new Espectador[filas][columnas];
    }

    public String getObra() {
        return obra;
    }

    public void setObra(String obra) {
        this.obra = obra;
    }

    public void reservarButaca(int fila, int columna, Espectador e) throws AsientoOcupadoException {
        if (fila < 0 || fila >= butacas.length || columna < 0 || columna >= butacas[0].length) {
            throw new IllegalArgumentException("A posición indicada está fóra dos límites da sala.");
        }

        if (butacas[fila][columna] != null) {
            throw new AsientoOcupadoException("A butaca xa está ocupada por outro espectador.");
        }

        butacas[fila][columna] = e;
    }

    public int butacasLibres() {
        int contadorLibres = 0;
        for (int i = 0; i < butacas.length; i++) {
            for (int j = 0; j < butacas[i].length; j++) {
                if (butacas[i][j] == null) {
                    contadorLibres++;
                }
            }
        }
        return contadorLibres;
    }

    public void imprimirMapa() {
        for (int i = 0; i < butacas.length; i++) {
            for (int j = 0; j < butacas[i].length; j++) {
                if (butacas[i][j] == null) {
                    System.out.print("[ L ] ");
                } else {
                    System.out.print("[ X ] ");
                }
            }
            System.out.println();
        }
    }
}