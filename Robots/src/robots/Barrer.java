package robots;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class Barrer extends Robot{

    public Barrer(int bateria, String nombre) {
        super(bateria, nombre);
        letra='b';
    }

    @Override
    public void ejecutar(char[][] tablero) {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[0].length; j++) {
                if(bateria>0){
                    tablero[i][j]=letra;
                    bateria--;
                }else{
                    i=tablero.length+1;
                    j=tablero.length+1;
                }
            }
        }
    }
    
    public void clean(){
        System.out.println("Probando el robot que barre");
    }
    
}
