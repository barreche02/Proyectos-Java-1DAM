/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema3;

import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class EjIf {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     
     Scanner teclado = new Scanner(System.in);
    System.out.println("El alumno está más inquiero de lo normal sin ningún motivo aparente antes de que comience el examen.");
     boolean pre1 = teclado.nextBoolean();
    System.out.println("Ha realizado una broma antes de comenzar el examen sobre la dificultad de éste.");
     boolean pre2 = teclado.nextBoolean();
    System.out.println("No realiza los ejercicios de clase y espera a que se lo pase un compañero o que lo resuelva el profesor en clase.");
     boolean pre3 = teclado.nextBoolean();
    System.out.println("No ha mirado nada en casa de lo que se ha visto en clase.");
     boolean pre4 = teclado.nextBoolean();
    System.out.println("En cuanto puede, usa el móvil, y además en el ordenador, durante las clases, juega algún videojuego (ej: juego del ping pong).");
     boolean pre5 = teclado.nextBoolean();
    System.out.println("Bromea sobre el coche del profesor de programación, deseando realmente que se le estropee (aún más), y así que no haya clase.");
     boolean pre6 = teclado.nextBoolean();
    System.out.println("Habla con los compañeros mientras el profesor explica en clase.");
     boolean pre7 = teclado.nextBoolean();
    System.out.println("Llega tarde a clase algunos días y fantasea con la idea que todos los viernes sean huelga.");
     boolean pre8 = teclado.nextBoolean();
    System.out.println("Escribe sout literalmente en su código sin saber que es una abreviación corta de System.Out.Println().");
     boolean pre9 = teclado.nextBoolean();
    System.out.println("No sabe cómo enviar el archivo del examen al aula virtual.");
     boolean pre10 = teclado.nextBoolean();
    int puntos = 0;
     if(pre1){
      puntos = puntos + 3;
    }
     if(pre2){
      puntos = puntos + 3;
    }
     if(pre3){
      puntos = puntos + 3;
    }
     if(pre4){
      puntos = puntos + 3;
    }
     if(pre5){
      puntos = puntos + 3;
    }
     if(pre6){
      puntos = puntos + 3;
    }
     if(pre7){
      puntos = puntos + 3;
    }
     if(pre8){
      puntos = puntos + 3;
    }
     if(pre9){
      puntos = puntos + 3;
    }
     if(pre10){
      puntos = puntos + 3;
    }
     if(puntos<=10){
         System.out.println("¡Enhorabuena! Todo apunta a que vas a aprobar tu primera práctica de la asignatura de programación.");
     }else if(puntos<=22){
         System.out.println("Cuidado, porque vas muy justo, estas en la cuerda floja y estás viendo a lo lejos la bola de nieve.");
     }else{
         System.out.println("La bola de nieve ha llegado y te ha engullido. Ponte las pilas antes que sea tarde.");
     }
   }
       
}
