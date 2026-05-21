public class AppTorneo {
    public static void main(String[] args) {
        Xogador xogador1 = new Xogador("Faker", 15000, 300);
        Xogador xogador2 = new Xogador("Caps", 12500, 250);
        Xogador xogador3 = new Xogador("Rekkles", 18000, 400);

        Equipo<Xogador> equipo = new Equipo<>("Dream Team");

        equipo.addMembro(xogador1);
        equipo.addMembro(xogador2);
        equipo.addMembro(xogador3);

        System.out.println("--- Rexistro do Equipo: " + equipo.getNomeEquipo() + " ---");

        for (Xogador x : equipo.getMembros()) {
            System.out.println(x.toString());
        }

        System.out.println("--------------------------------------------------");
        System.out.println("Nivel medio do equipo: " + equipo.nivelMedioEquipo());
    }
}