public class Vehiculo {
    private final String matricula;
    private String marca;
    private String modelo;
    private String estado;

    public Vehiculo(String matricula, String marca, String modelo) {
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.estado = "pendente";
    }

    public String getMatricula() {
        return matricula;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (!estado.equals("pendente") && !estado.equals("en_reparacion") && !estado.equals("rematado")) {
            throw new IllegalArgumentException("Estado non recoñecido.");
        }
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "[" + matricula + "] " + marca + " " + modelo + " | Estado: " + estado;
    }
}