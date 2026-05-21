import java.util.ArrayList;

public class ZonaReparacion {
    private final String nome;
    private final int capacidadeMax;
    private ArrayList<Vehiculo> listaVehiculos;

    public ZonaReparacion(String nome, int capacidadeMax) {
        this.nome = nome;
        this.capacidadeMax = capacidadeMax;
        this.listaVehiculos = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public int getCapacidadeMax() {
        return capacidadeMax;
    }

    public int numeroVehiculosActuais() {
        return listaVehiculos.size();
    }

    public Vehiculo buscarVehiculo(String matricula) {
        for (Vehiculo v : listaVehiculos) {
            if (v.getMatricula().equals(matricula)) {
                return v;
            }
        }
        return null;
    }

    public int addVehiculo(Vehiculo v) {
        if (numeroVehiculosActuais() >= capacidadeMax) {
            return -2;
        }
        if (buscarVehiculo(v.getMatricula()) != null) {
            return -1;
        }
        listaVehiculos.add(v);
        return listaVehiculos.size() - 1;
    }

    public boolean eliminarVehiculo(String matricula) {
        Vehiculo v = buscarVehiculo(matricula);
        if (v != null) {
            listaVehiculos.remove(v);
            return true;
        }
        return false;
    }

    public void cambiarEstadoVehiculo(String matricula, String novoEstado) throws VehiculoNonExisteException {
        Vehiculo v = buscarVehiculo(matricula);
        if (v == null) {
            throw new VehiculoNonExisteException("O vehículo non existe nesta zona.");
        }
        v.setEstado(novoEstado);
    }

    public ArrayList<Vehiculo> getListaVehiculos() {
        return listaVehiculos;
    }

    @Override
    public String toString() {
        return nome + " - Ocupación: " + numeroVehiculosActuais() + "/" + capacidadeMax + " vehículos";
    }
}