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
public class DiaSemana {

    /**
     * @param args the command line arguments
     */
      public static void main(String[] args) {
     Scanner teclado = new Scanner(System.in);
    /*
    System.out.println("introduce una letra");
     char letra = teclado.next().charAt(0);
    if(letra == 'l'|| letra=='L'){
        System.out.println("el da es lunes");
    }else if(letra == 'm'|| letra=='M'){
        System.out.println("el dia es martes");
    }else if(letra == 'x'|| letra=='X'){
        System.out.println("el dia es miercoles");
    }else if(letra == 'j'|| letra=='J'){
        System.out.println("el dia es jueves");
    }else if(letra == 'v'|| letra=='V'){
        System.out.println("el dia es viernes");
    }else if(letra == 's'|| letra=='S'){
        System.out.println("el dia es sabado");
    }else if(letra == 'd'|| letra=='D'){
        System.out.println("el dia es domingo");
    }else{
        System.out.println("no es ningun dia");
    }
  }*/
    
    /*
    char letra = teclado.next().charAt(0);
          switch (letra) {
              case 'l':
              case 'L':
                  System.out.println("el da es lunes");
                  break;
              case 'm':
              case 'M':
                  System.out.println("el dia es martes");
                  break;
              case 'x':
              case 'X':
                  System.out.println("el dia es miercoles");
                  break;
              case 'j':
              case 'J':
                  System.out.println("el dia es jueves");
                  break;
              case 'v':
              case 'V':
                  System.out.println("el dia es viernes");
                  break;
              case 's':
              case 'S':
                  System.out.println("el dia es sabado");
                  break;
              case 'd':
              case 'D':
                  System.out.println("el dia es domingo");
                  break;
              default:
                  System.out.println("no es ningun dia");
                  break;
          }
    
    */
    /*
    public static void main(String[] args) {
     Scanner teclado = new Scanner(System.in);
    System.out.println("introduce una letra");
     char letra = teclado.next().charAt(0);
        switch (letra) {
            case 'l', 'L' -> System.out.println("el dia es lunes");
            case 'm', 'M' -> System.out.println("el dia es martes");
            case 'x', 'X' -> System.out.println("el dia es miercoles");
            case 'j', 'J' -> System.out.println("el dia es jueves");
            case 'v', 'V' -> System.out.println("el dia es viernes");
            case 's', 'S' -> System.out.println("el dia es sabado");
            case 'd', 'D' -> System.out.println("el dia es domingo");
            default -> System.out.println("no es ningun dia");
        }
  }
*/  System.out.println("introduce la nota");
    int nota = teclado.nextInt();
          switch (nota) {
              case 1:
              case 2:
              case 3:
              case 4:
              case 0:
                  System.out.println("insuficiente");
                  break;
              case 5:
                  System.out.println("suficiente");
              case 6:
                  System.out.println("bien");
                  break;
              case 7:
              case 8:
                  System.out.println("notable");
                  break;
              case 9:
              case 10:
                  System.out.println("sobresaliente");
                  break;
              default:
                  System.out.println("error");
                  break;
          }
    
      } 
}
