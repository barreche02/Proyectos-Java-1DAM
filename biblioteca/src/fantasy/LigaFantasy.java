/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fantasy;

import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class LigaFantasy {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int ran;
        String [] nombresFutbolistas={"papu","Messi", "Ronaldo", "Neymar", "Mbappé", "Haaland", "Benzema", "Lewandowski", "Suárez", "Griezmann", "DiMaría", "Kane", "Modrić", "DeBruyne", "Pogba", "Casemiro", "Kroos", "Iniesta", "Xavi", "Pedri", "Gavi", "Saka", "Ramos", "Marcelo", "Alves", "Maldini", "Piqué", "Totti", "Henry", "Drogba", "Kaká", "Rivaldo", "Tevez", "Neuer", "Buffon", "Courtois", "Oblak", "Ederson", "Ter Stegen", "Handanović", "Donnarumma", "Lloris"};
        String [] posFutbolistas={"Delantero","Delantero", "Delantero", "Delantero", "Delantero", "Delantero", "Delantero", "Delantero", "Delantero", "Delantero", "Delantero", "Delantero", "Medio", "Medio", "Medio", "Medio", "Medio", "Medio", "Medio", "Medio", "Medio", "Medio", "Defensa", "Defensa", "Defensa", "Defensa", "Defensa", "Defensa", "Defensa", "Defensa", "Defensa", "Defensa", "Defensa", "Portero", "Portero", "Portero", "Portero", "Portero", "Portero", "Portero"};
        String [] nombreEquipos={"malaga","Inter Miami", "Al Nassr", "Al-Hilal", "PSG", "Manchester City", "Real Madrid", "Barcelona", "Atlético de Madrid", "Barcelona", "Juventus", "Tottenham", "Real Madrid", "Manchester City", "Manchester United", "Real Madrid", "Real Madrid", "Barcelona", "Barcelona", "Barcelona", "Barcelona", "Arsenal", "Real Madrid", "Real Madrid", "Barcelona", "AC Milan", "Barcelona", "Barcelona", "Arsenal", "Chelsea", "Milan", "Barcelona", "Juventus", "Juventus", "Bayern", "Paris SG", "Atlético de Madrid", "Manchester City", "Barcelona", "Inter Milan", "Milan", "Tottenham"};
        Futbolista[]futbolistas=new Futbolista[25];
        for (int i = 0; i < futbolistas.length; i++) {
            do{
            ran=(int)(Math.random()*40);    
            }while(nombresFutbolistas[ran]==null);
            futbolistas[i]=new Futbolista(nombresFutbolistas[ran],posFutbolistas[ran],nombreEquipos[ran]);
            nombresFutbolistas[ran]=null;
        }
        Jugador[]jugadores=new Jugador[5];
        Scanner sc = new Scanner(System.in);
        String nom="";
        int cont=0;
        for (int i = 0; i < jugadores.length; i++) {
            Futbolista[]futbolistasCinco=new Futbolista[5];
            System.out.println("introduce nombre jugador");
            nom=sc.next();
            for (int j = 0; j < futbolistasCinco.length; j++) {
                futbolistasCinco[j]=futbolistas[cont];
                cont++;
            }
            jugadores[i]=new Jugador(nom,futbolistasCinco);
        }
        Liga l = new Liga("1B.DAM",jugadores);
        System.out.println(l);
    }
    
}
