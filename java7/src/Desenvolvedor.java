public class Desenvolvedor {
    private final String idEmpleado;
    private String nome;
    private String especialidade;
    private String seniority;

    public Desenvolvedor(String idEmpleado, String nome, String especialidade) {
        this.idEmpleado = idEmpleado;
        this.nome = nome;
        if (!especialidade.equals("Frontend") && !especialidade.equals("Backend") && !especialidade.equals("Fullstack")) {
            throw new IllegalArgumentException("A especialidade debe ser Frontend, Backend ou Fullstack.");
        }
        this.especialidade = especialidade;
        this.seniority = "Junior";
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        if (!especialidade.equals("Frontend") && !especialidade.equals("Backend") && !especialidade.equals("Fullstack")) {
            throw new IllegalArgumentException("A especialidade debe ser Frontend, Backend ou Fullstack.");
        }
        this.especialidade = especialidade;
    }

    public String getSeniority() {
        return seniority;
    }

    public void setSeniority(String seniority) {
        if (!seniority.equals("Junior") && !seniority.equals("Mid") && !seniority.equals("Senior")) {
            throw new IllegalArgumentException("O seniority debe ser Junior, Mid ou Senior.");
        }
        this.seniority = seniority;
    }

    @Override
    public String toString() {
        return "[" + idEmpleado + "] " + nome + " | " + especialidade + " (" + seniority + ")";
    }
}