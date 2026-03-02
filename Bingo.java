/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class Bingo {
    public void bingo() {
        
        String[] bingo ={"B", "I", "N", "G", "O"};
        
        for (int lirik = 0; lirik <= 5; lirik++){
            System.out.println("There was a farmer who had a dog");
            System.out.println("And bingo was his name");
            
            for (int ulang = 0; ulang < 3; ulang++){
                for (int i = 0; i < 5; i++){
                    if (i < lirik){
                        System.out.print("clap ");
                    }else{
                        System.out.print(bingo[i] + " ");
                    }
                }
                System.out.println();
            }
            System.out.println("And Bingo was his name-o");
        }
    }
}
