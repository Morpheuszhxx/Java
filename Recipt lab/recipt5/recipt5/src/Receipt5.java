/**
 * Receipt2.java  
 *
 * @author - Morpheus Zhang
 * @author - APCS_A_per_0
 *
 */ 
import java.util.Scanner;



public class Receipt5
{
   public static void main(String[] args)
   {
      String highSchoolName = "BasisIndependent";
      double item1 = 50.0;
      double item2 = 50.0;
      double item3 = 50.0;
      double item4 = 50.0;
      String seperaterAstericks = "**************************************";
      String astericksSpaces = "*                                    *";
      int ordernumber = 5;//(int) Math.random()*100;
      int itmqty = 4;//(int) Math.random()*10;
      int itmnumb = 3;//(int) Math.random()*10;
      Scanner itmam = new Scanner(System.in);
      itmam.nextLine();
      System.out.println("how many item do you want??");
      itmqty = itmam.nextInt();
      itmam.nextLine();
      System.out.println("what is your name??");
      String rcptnm = itmam.nextLine();
//      System.out.println("whatsname");
      String hsname = itmam.nextLine();
//      if(
//         itmnumb >= 4;
//         itmnumb = (int) Math.random()*10;
//      )
      
      double total = itmqty*item1;
//      java.util.Random();
//      Math.random();
      String astring = ("*            mistery shop            *");
      System.out.println("**************************************");
      System.out.println("*                                    *");
      System.out.println("*              Welcome               *");
      System.out.println(astring);
      System.out.println("*      " + (astring.substring(13,16))  + itmnumb);
      System.out.println("*                                    *");
      System.out.println("*     item ..............$ " + item1 + "      *");                      
      System.out.println("*     item ..............$ " + item2 + "     *");    
      System.out.println("*     item ..............$ " + item3 + "     *");     
      System.out.println("*     item ..............$ " + item4 +"      *");       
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
      System.out.println("*     " + itmqty + "        Drink       " + itmqty*item1 + "       *");
      System.out.println(seperaterAstericks);
      System.out.println("*    Subtotal" + "       " + total + "              *");
      System.out.println("*    Tax and fees  " + total*0.12/*(total + ((total*10.2)*100)/100)*/ + "              *");
      double tax = (double)((total*0.12)*100/100.0);
      double tot = (total + (tax)*100/100.0);
      System.out.println("*    Total         " + tot + "              *");
      
      System.out.println(seperaterAstericks);

   }
}