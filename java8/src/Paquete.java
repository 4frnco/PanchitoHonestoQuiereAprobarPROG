public class Paquete {
    private final String codigoRastrexo;
    private String destinatario;
    private double pesoKg;
    private String estadoEnvio;

    public Paquete(String codigoRastrexo, String destinatario, double pesoKg) {
        if (pesoKg <= 0) {
            throw new IllegalArgumentException("O peso debe ser maior que 0.");
        }
        this.codigoRastrexo = codigoRastrexo;
        this.destinatario = destinatario;
        this.pesoKg = pesoKg;
        this.estadoEnvio = "Almacen";
    }

    public String getCodigoRastrexo() {
        return codigoRastrexo;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public String getEstadoEnvio() {
        return estadoEnvio;
    }

    public void setEstadoEnvio(String estadoEnvio) {
        this.estadoEnvio = estadoEnvio;
    }

    @Override
    public String toString() {
        return "Rastrexo: " + codigoRastrexo + " - Para: " + destinatario + " | Peso: " + pesoKg + "kg | Estado: " + estadoEnvio;
    }
}