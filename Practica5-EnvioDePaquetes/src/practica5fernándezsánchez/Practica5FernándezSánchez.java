package practica5fernándezsánchez;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class Practica5FernándezSánchez {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Envio[]envios=new Envio[20];
        int numEnvios=0;
        int resp;
        do{
            System.out.println("1. Envío general  2. Envío exprés  3. Envío internacional  4. Mostrar envíos  5. Salir");
            resp=leerEntero(sc);
            switch(resp){
                case 1:           
                    if(numEnvios<20){
                        System.out.println("Introduce el peso");
                    double peso=leerDecimal(sc);
                    System.out.println("Introduce la distancia");
                    int distancia=leerEntero(sc);
                    envios[numEnvios]=new Envio(distancia, peso);
                    numEnvios++;    
                    }else{
                        System.out.println("Almacén lleno");
                    }
                    
                    break;
                case 2:
                    if(numEnvios<20){
                        System.out.println("Introduce el peso");
                    double peso=leerDecimal(sc);
                    System.out.println("Introduce la distancia");
                    int distancia=leerEntero(sc);
                    System.out.println("Introduce la prioridad (1/2/3)");
                    int prioridad=leerEntero(sc);
                    envios[numEnvios]=new EnvioExpress(distancia, peso, prioridad);
                    numEnvios++;
                    }else{
                        System.out.println("Almacén lleno");
                    }                  
                    break;
                case 3:                
                    if(numEnvios<20){
                        System.out.println("Introduce el peso");
                    double peso=leerDecimal(sc);
                    if(peso>50){
                        System.out.println("Exceso de peso");
                    }else{
                      System.out.println("Introduce la distancia");
                    int distancia=leerEntero(sc);
                    envios[numEnvios]=new EnvioInternacional(distancia, peso);
                    numEnvios++;  
                    }                
                    }else{
                        System.out.println("Almacén lleno");
                    }
                    
                    break;
                case 4:
                    for (int i = 0; i < numEnvios; i++) {
                        System.out.println(envios[i]);
                    }
                    break;
                case 5:
                    /*
                    if(envios[0]!=null){
                    System.out.println(envios[0].calcularCosto(envios[0].getPeso()));
                    System.out.println(envios[0].estimarDiasEntrega(envios[0].getDistancia()));   
                    }        
                    */
                    System.out.println("Has salido del programa");
                    break;
            }
        }while(resp!=5);
    }
    

    // Pide un número entero y no deja seguir hasta que se escriba uno válido
    private static int leerEntero(Scanner sc) {
        while (true) {
            try {
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Eso no es un número. Prueba otra vez:");
                sc.next();
            }
        }
    }

    // Pide un número decimal y no deja seguir hasta que se escriba uno válido
    private static double leerDecimal(Scanner sc) {
        while (true) {
            try {
                return sc.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Eso no es un número. Prueba otra vez:");
                sc.next();
            }
        }
    }
}
