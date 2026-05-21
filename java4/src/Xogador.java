public class Xogador implements Competitivo {
    private final String nickname;
    private int puntosExperiencia;
    private int horasXogadas;

    public Xogador(String nickname, int puntosExperiencia, int horasXogadas) {
        this.nickname = nickname;
        this.puntosExperiencia = puntosExperiencia;
        this.horasXogadas = horasXogadas;
    }

    public String getNickname() {
        return nickname;
    }

    public int getPuntosExperiencia() {
        return puntosExperiencia;
    }

    public void setPuntosExperiencia(int puntosExperiencia) {
        this.puntosExperiencia = puntosExperiencia;
    }

    public int getHorasXogadas() {
        return horasXogadas;
    }

    public void setHorasXogadas(int horasXogadas) {
        this.horasXogadas = horasXogadas;
    }

    @Override
    public double calcularNivel() {
        if (horasXogadas == 0) {
            return 0.0;
        }
        return (double) puntosExperiencia / horasXogadas;
    }

    @Override
    public String toString() {
        return "Xogador: " + nickname + " | Experiencia: " + puntosExperiencia + " | Horas: " + horasXogadas + " | Nivel: " + calcularNivel();
    }
}