public class Estadisticas {

    private static final String[] MIEMBROS = {"Izan", "Carles", "Julio", "Marc"};
    private static final String[] TECNOLOGIAS = {"Java", "Kotlin", "SQL", "Git", "GitHub"};
    private static final String[] ASIGNATURAS = {
        "Desarrollo de interfaces",
        "Programacion de servicios y procesos",
        "Acceso a datos",
        "Programacion multimedia y dispositivos moviles",
        "Sistemas de gestion empresarial"
    };

    public static void mostrar() {
        System.out.println("========================");
        System.out.println("   ESTADISTICAS");
        System.out.println("========================");
        System.out.println("Numero de miembros: " + MIEMBROS.length);
        System.out.println("Numero de tecnologias: " + TECNOLOGIAS.length);
        System.out.println("Numero de asignaturas: " + ASIGNATURAS.length);
        System.out.println("Nombre mas largo: " + nombreMasLargo());
        System.out.println();
    }

    private static String nombreMasLargo() {
        String masLargo = MIEMBROS[0];
        for (String nombre : MIEMBROS) {
            if (nombre.length() > masLargo.length()) {
                masLargo = nombre;
            }
        }
        return masLargo;
    }
}
