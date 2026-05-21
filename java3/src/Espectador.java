public class Espectador {
    private final String dni;
    private String nome;

    public Espectador(String dni, String nome) {
        this.dni = dni;
        this.nome = nome;
    }

    public String getDni() {
        return dni;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Espectador: " + nome + " - DNI: " + dni;
    }
}