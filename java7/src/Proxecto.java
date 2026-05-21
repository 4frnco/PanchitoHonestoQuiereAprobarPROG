import java.util.ArrayList;

public class Proxecto {
    private final String nomeProxecto;
    private final int maxProgramadores;
    private ArrayList<Desenvolvedor> equipoActivo;

    public Proxecto(String nomeProxecto, int maxProgramadores) {
        this.nomeProxecto = nomeProxecto;
        this.maxProgramadores = maxProgramadores;
        this.equipoActivo = new ArrayList<>();
    }

    public String getNomeProxecto() {
        return nomeProxecto;
    }

    public int getMaxProgramadores() {
        return maxProgramadores;
    }

    public Desenvolvedor getDesenvolvedor(String id) {
        for (Desenvolvedor d : equipoActivo) {
            if (d.getIdEmpleado().equals(id)) {
                return d;
            }
        }
        return null;
    }

    public int addDesenvolvedor(Desenvolvedor d) {
        if (equipoActivo.size() >= maxProgramadores) {
            return -2;
        }
        if (getDesenvolvedor(d.getIdEmpleado()) != null) {
            return -1;
        }
        equipoActivo.add(d);
        return equipoActivo.size() - 1;
    }

    public boolean eliminarDesenvolvedor(String id) {
        Desenvolvedor d = getDesenvolvedor(id);
        if (d != null) {
            equipoActivo.remove(d);
            return true;
        }
        return false;
    }

    public void ascenderDesenvolvedor(String id, String novoSeniority) throws DesenvolvedorNonExisteException {
        Desenvolvedor d = getDesenvolvedor(id);
        if (d == null) {
            throw new DesenvolvedorNonExisteException("Non se atopou o desenvolvedor co ID " + id + " neste proxecto.");
        }
        d.setSeniority(novoSeniority);
    }

    public ArrayList<Desenvolvedor> listarPorEspecialidade(String especialidadeBusca) {
        ArrayList<Desenvolvedor> filtrados = new ArrayList<>();
        for (Desenvolvedor d : equipoActivo) {
            if (d.getEspecialidade().equals(especialidadeBusca)) {
                filtrados.add(d);
            }
        }
        return filtrados;
    }

    public ArrayList<Desenvolvedor> getEquipoActivo() {
        return equipoActivo;
    }
}