import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc =  new Scanner(System.in);
        int option = -1;

        while (option != 0) {
            System.out.println("1. bosque embrujado");
            System.out.println("2. castillo");
            System.out.println("3. volcan");
            System.out.println("elige un nivel: ");
            option = sc.nextInt();

            Nivel nivel = null;

           switch (option) {
            case 1:
                nivel = new NivelBosque();
                
                break;

                 case 2:
                nivel = new NivelCastillo();
                
                break;
           
                   case 3:
                nivel = new Volcan();
                
                break;
                case 0:
            default:
                System.out.println("opcion invalida");
                break;

           }if (nivel != null) {
            nivel.jugar();
            
           }
            
        }

sc.close();



    }}