/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package pkg25550589_examen_1;

import java.util.Scanner;

/**
 *
 * @author invitado
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      Scanner imput = new Scanner (System.in );
      int nata,cicli, carre,tiemp ; 
      System.out.println("cual fue tu tiempo en la prueba de nata ");
      nata = imput.nextInt();
      System.out.println("cual fue tu tiempo en la prueba de cicli  ");
      cicli  = imput.nextInt();
      System.out.println("cual fue tu tiempo en la prueba de carre  ");
      carre = imput.nextInt();
      tiemp = nata + cicli + carre; 
      // SI LA PRUEBA ES MAÑOR A 60 YA NO ES 
      if ((tiemp >=120) && (tiemp <=60)){
      System.out.println("calificacion Excelente");
      //SI LA PRUEBA ES MAÑOR A 70 YA NO ES 
    } else if  ((tiemp >=150) && (tiemp <=70)){
      System.out.println("calificacion buena  ");

    } else if ((tiemp >=60) && (tiemp >=70)) {
    } System.out.println("calificacion regular ");  
    }
}
