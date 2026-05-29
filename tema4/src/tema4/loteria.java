/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema4;

/**
 *
 * @author mnedac
 */
public class loteria {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        double []arrayloteria1={7,2,4,8,0};
        double []arrayloteria2={8,8,0,0,8};
        double []arrayloteria3={0,5,4,9,0};
        double []arrayloteria4={8,6,1,4,8};
        double []arrayloteria5={7,2,8,9,7};
        double []arrayloteria6={2,6,5,9,0};
        double []arrayloteria7={0,3,3,4,7};
        double []arrayloteria8={7,1,1,9,8};
        double []arrayloteria9={6,6,4,1,3};
        double []arrayloteria10={7,9,1,4,0};
        int cont=0;
        for (int i = 0; i < 10; i++) {
            if(arrayloteria1[4]==i){
               cont++; 
            }
            if(arrayloteria1[4]==i){
               cont++; 
            }
            if(arrayloteria2[4]==i){
               cont++; 
            }
            if(arrayloteria3[4]==i){
               cont++; 
            }
            if(arrayloteria4[4]==i){
               cont++; 
            }
            if(arrayloteria5[4]==i){
               cont++; 
            }
            if(arrayloteria6[4]==i){
               cont++; 
            }
            if(arrayloteria7[4]==i){
               cont++; 
            }
            if(arrayloteria8[4]==i){
               cont++; 
            }
            if(arrayloteria9[4]==i){
               cont++; 
            }
            if(arrayloteria10[4]==i){
               cont++; 
            }
            
            System.out.println("el numero "+i+" sale "+cont+" veces");
            cont=0;
        }
            
        
        
        
        
    }
    
}
