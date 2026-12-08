import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

    Scanner sc = new Scanner(System.in);
     int option = -1;

    while (option !=0) {
         System.out.println("1. bosque embrujado");
         System.out.println("2.castillo embrujado");
         System.out.println("3.volcan ");
         System.out.println("elige un nivel");
         option = sc.nextInt();

         Nivel nivel = null;

          if (option == 1) {
        nivel = new NivelBosque();
        
    }else if (option == 2) {
        nivel = new NivelCastillo();
        
    }else if (option == 3) {
        nivel = new NivelVolcan();
        
    }else if (option != 0) {
        System.out.println("no valido");
    }

        if (nivel !=null) {
       nivel.jugar();
            
        }
        
    
          
    }

    sc.close();
   
    

      

    
    }}