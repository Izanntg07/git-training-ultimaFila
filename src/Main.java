import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("========================");
            System.out.println("     TEAM GENERATOR");
            System.out.println("========================");
            System.out.println("Equipo: Ultima Fila");
            System.out.println();
            System.out.println("1. Ver miembros");
            System.out.println("2. Ver tecnologias");
            System.out.println("3. Ver informacion del proyecto");
            System.out.println("5. Ver asignaturas");
            System.out.println("7. Ver informacion ampliada");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");

            String entrada = sc.nextLine().trim();

            try {
                opcion = Integer.parseInt(entrada);

                if (opcion < 0 || opcion > 7) {
                    System.out.println();
                    System.out.println("Debes introducir una opcion del menu.");
                    System.out.println();
                    continue;
                }

            } catch (NumberFormatException e) {
                System.out.println();
                System.out.println("Debes introducir un numero.");
                System.out.println();
                continue;
            }

            System.out.println();

            switch (opcion) {
                case 1:
                    miembros.mostrar();
                    break;

                case 2:
                    Tecnologias.mostrar();
                    break;

                case 3:
                    Info.mostrar();
                    break;

                case 5:
                    Asignaturas.mostrar();
                    break;

                case 6:
                    Estadisticas.mostrar();
                    break;

                case 7:
                    InfoAmpliada.mostrar();
                    break;

                case 0:
                    System.out.println("ADIOS");
                    break;

                default:
                    System.out.println("Opcion no valida.");
                    System.out.println();
            }
        }

        sc.close();
    }
}
