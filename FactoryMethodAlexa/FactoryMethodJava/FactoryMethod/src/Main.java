import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n1. Bosque Oscuro");
            System.out.println("2. Castillo Embrujado");
            System.out.println("3. Volcan Infernal");
            System.out.println("0. Salir");
            System.out.print("Elige un nivel: ");
            opcion = sc.nextInt();

            Nivel nivel = null;

            if (opcion == 1) {
                nivel = new NivelBosque();
            } else if (opcion == 2) {
                nivel = new NivelCastillo();
            } else if (opcion == 3) {
                nivel = new NivelVolcan();
            } else if (opcion != 0) {
                System.out.println("Opcion invalida");
            }

            if (nivel != null) {
                nivel.jugar();
            }
        }

        sc.close();
    }
}
