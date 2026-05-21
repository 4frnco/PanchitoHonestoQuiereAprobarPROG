public class Paciente {
    private final String sip;
    private String nomePaciente;
    private String patoloxia;
    private int graoUrxencia;

    public Paciente(String sip, String nomePaciente, String patoloxia, int graoUrxencia) {
        this.sip = sip;
        this.nomePaciente = nomePaciente;
        this.patoloxia = patoloxia;
        setGraoUrxencia(graoUrxencia);
    }

    public String getSip() {
        return sip;
    }

    public String getNomePaciente() {
        return nomePaciente;
    }

    public void setNomePaciente(String nomePaciente) {
        this.nomePaciente = nomePaciente;
    }

    public String getPatoloxia() {
        return patoloxia;
    }

    public void setPatoloxia(String patoloxia) {
        this.patoloxia = patoloxia;
    }

    public int getGraoUrxencia() {
        return graoUrxencia;
    }

    public void setGraoUrxencia(int graoUrxencia) {
        if (graoUrxencia < 1 || graoUrxencia > 3) {
            throw new IllegalArgumentException("O grao de urxencia debe estar entre 1 e 3.");
        }
        this.graoUrxencia = graoUrxencia;
    }

    @Override
    public String toString() {
        return "SIP: " + sip + " - NOME: " + nomePaciente + " | Urxencia: " + graoUrxencia + " | Patoloxía: " + patoloxia;
    }
}