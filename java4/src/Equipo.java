import java.util.ArrayList;

public class Equipo<T extends Competitivo> {
    private String nomeEquipo;
    private ArrayList<T> membros;

    public Equipo(String nomeEquipo) {
        this.nomeEquipo = nomeEquipo;
        this.membros = new ArrayList<>();
    }

    public String getNomeEquipo() {
        return nomeEquipo;
    }

    public void setNomeEquipo(String nomeEquipo) {
        this.nomeEquipo = nomeEquipo;
    }

    public ArrayList<T> getMembros() {
        return membros;
    }

    public void addMembro(T membro) {
        membros.add(membro);
    }

    public double nivelMedioEquipo() {
        if (membros.isEmpty()) {
            return 0.0;
        }

        double sumaNiveis = 0;
        for (T membro : membros) {
            sumaNiveis += membro.calcularNivel();
        }

        return sumaNiveis / membros.size();
    }
}