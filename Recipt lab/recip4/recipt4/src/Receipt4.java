/**
 * Receipt2.java  
 *
 * @author - Morpheus Zhang
 * @author - APCS_A_per_0
 *
 */ 
import java.util.Scanner;



public class Receipt4
{
   public static void main(String[] args)
   {
      String highSchoolName = "BasisIndependent";
      double drinkCost = 1.50;
      double candyCost = 1.25;
      double hotDogCost = 2.75;
      double hamburgerCost = 3.50;
      String seperaterAstericks = "**************************************";
      String astericksSpaces = "*                                    *";
      int ordernumber = 5;//(int) Math.random()*100;
      int itmqty = 4;//(int) Math.random()*10;
      int itmnumb = 3;//(int) Math.random()*10;
      Scanner itmam = new Scanner(System.in);
      itmam.nextLine();
      System.out.println("how many drink do you want??");
      itmqty = itmam.nextInt();
      itmam.nextLine();
      System.out.println("what is your name??");
      String rcptnm = itmam.nextLine();
      System.out.println("whats school name");
      String hsname = itmam.nextLine();
//      if(
//         itmnumb >= 4;
//         itmnumb = (int) Math.random()*10;
//      )
      
      double total = itmqty*drinkCost;
//      java.util.Random();
//      Math.random();

      System.out.println("**************************************");
      System.out.println("*                                    *");
      System.out.println("*              Welcome               *");
      System.out.println("     " + hsname + " Snack Bar     ");
      System.out.println("*                                    *");
      System.out.println("*     Drink ..............$ " + drinkCost + "      *");                      
      System.out.println("*     Candy ..............$ " + candyCost + "     *");    
      System.out.println("*     Hot Dog ............$ " + hotDogCost + "     *");     
      System.out.println("*     Hamburger ..........$ " + hamburgerCost +"      *");       
      System.out.println("*                                    *");  
      System.out.println("*                                     ");
      System.out.println("* Name  -            " + rcptnm + "     ");
      System.out.println("**************************************");
      System.out.println(seperaterAstericks);
      System.out.println("*     Order number          " + ordernumber + "        *");
      System.out.println(astericksSpaces);
      System.out.println("*     QTY      ITEM      TOTAL       *");
      System.out.println(seperaterAstericks);
      System.out.println(astericksSpaces);
      System.out.println("*     " + itmqty + "        Drink       " + itmqty*drinkCost + "       *");
      System.out.println(seperaterAstericks);
      System.out.println("*    Subtotal" + "       " + total + "              *");
      System.out.println("*    Tax and fees  " + total*0.12/*(total + ((total*10.2)*100)/100)*/ + "              *");
      double tax = (double)((total*0.12)*100/100.0);
      double tot = (total + (tax)*100/100.0);
      System.out.println("*    Total         " + tot + "              *");
      System.out.println(seperaterAstericks);

   }
}