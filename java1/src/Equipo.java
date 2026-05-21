public class Equipo {
    private final String codigo;
    private String procesador;
    private int ram;
    private int disco;
    private String estado;

    public Equipo(String codigo, String procesador, int ram, int disco) {
        this.codigo = codigo;
        this.procesador = procesador;
        this.ram = ram;
        this.disco = disco;
        this.estado = "operativo";
    }

    public String getCodigo() {
        return codigo;
    }

    public String getProcesador() {
        return procesador;
    }

    public void setProcesador(String procesador) {
        this.procesador = procesador;
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public int getDisco() {
        return disco;
    }

    public void setDisco(int disco) {
        this.disco = disco;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (!estado.equals("operativo") && !estado.equals("avariado") && !estado.equals("mantemento")) {
            throw new IllegalArgumentException("Estado non recoñecido. Valores válidos: operativo, avariado, mantemento");
        }
        this.estado = estado;
    }

    @Override
    public String toString() {
        return codigo + " - " + procesador + " | RAM: " + ram + "GB | Disco: " + disco + "GB | Estado: " + estado;
    }
}