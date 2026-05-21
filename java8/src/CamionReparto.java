import java.util.ArrayList;

public class CamionReparto {
    private final String matriculaCamion;
    private final double pesoMaximoSoportado;
    private ArrayList<Paquete> carga;

    public CamionReparto(String matriculaCamion, double pesoMaximoSoportado) {
        this.matriculaCamion = matriculaCamion;
        this.pesoMaximoSoportado = pesoMaximoSoportado;
        this.carga = new ArrayList<>();
    }

    public String getMatriculaCamion() {
        return matriculaCamion;
    }

    public double getPesoMaximoSoportado() {
        return pesoMaximoSoportado;
    }

    public double getPesoActual() {
        double total = 0;
        for (Paquete p : carga) {
            total += p.getPesoKg();
        }
        return total;
    }

    public int addPaquete(Paquete p) {
        for (Paquete pack : carga) {
            if (pack.getCodigoRastrexo().equals(p.getCodigoRastrexo())) {
                return -1;
            }
        }
        if (getPesoActual() + p.getPesoKg() > pesoMaximoSoportado) {
            return -2;
        }
        carga.add(p);
        return 1;
    }

    public boolean descargarPaquete(String codigo) {
        for (Paquete p : carga) {
            if (p.getCodigoRastrexo().equals(codigo)) {
                carga.remove(p);
                return true;
            }
        }
        return false;
    }

    public void marcarComoEntregado(String codigo) throws PaqueteExtraviadoException {
        for (Paquete p : carga) {
            if (p.getCodigoRastrexo().equals(codigo)) {
                p.setEstadoEnvio("Entregado");
                return;
            }
        }
        throw new PaqueteExtraviadoException("O paquete " + codigo + " non se atopa no camión.");
    }

    public ArrayList<Paquete> getCarga() {
        return carga;
    }
}