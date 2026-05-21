import java.util.ArrayList;

public class Aula {
    private final String nome;
    private final int numMaxEquipos;
    private ArrayList<Equipo> equipos;

    public Aula(String nome, int numMaxEquipos) {
        this.nome = nome;
        this.numMaxEquipos = numMaxEquipos;
        this.equipos = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public int getNumMax() {
        return numMaxEquipos;
    }

    public int numeroEquipos() {
        return equipos.size();
    }

    public Equipo getEquipo(String codigo) {
        for (Equipo equipo : equipos) {
            if (equipo.getCodigo().equals(codigo)) {
                return equipo;
            }
        }
        return null;
    }

    public int addEquipo(Equipo equipo) {
        if (numeroEquipos() >= numMaxEquipos) {
            return -2;
        }
        if (getEquipo(equipo.getCodigo()) != null) {
            return -1;
        }
        equipos.add(equipo);
        return equipos.size() - 1;
    }

    public boolean eliminarEquipo(String codigo) {
        Equipo equipoAEliminar = getEquipo(codigo);
        if (equipoAEliminar != null) {
            equipos.remove(equipoAEliminar);
            return true;
        }
        return false;
    }

    public void cambiarEstadoEquipo(String codigo, String novoEstado) throws EquipoNonExisteException {
        Equipo equipo = getEquipo(codigo);
        if (equipo == null) {
            throw new EquipoNonExisteException("Non se atopou o equipo con código " + codigo);
        }
        equipo.setEstado(novoEstado);
    }

    public ArrayList<Equipo> getListaEquipos() {
        return equipos;
    }

    @Override
    public String toString() {
        return "Aula " + nome + " - " + numeroEquipos() + "/" + numMaxEquipos + " equipos rexistrados";
    }
}