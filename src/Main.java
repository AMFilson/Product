import java.util.Scanner;

public class Main {

  /*
   * Name: Main
   * Author:Andrew Filson
   * Date: Mar 27th 2026
   * Desc: a simulated Store cataloguing system where all objects are created and tested
   */

  public Scanner universalInput = new Scanner(System.in);

  public static void main(String[] args) {
    /*Testing code will be placed here. It will be replaced with the full code later for the program*/

    /*A while loop starts the program until it is cancelled
    * It will display a main menu that allows the user to create,edit,remove or display products
    * Each menu item will lead to a function that will either be kept in main or a different file
    * (They will be in main for now) */
    boolean startProgram = true;
    while (startProgram) {
      System.out.println("Welcome to Rosa's Resources & Produce Kiosk System!");
      System.out.println("Please choose an option in the menu below using numbers (1-7):");
      System.out.println("1) Create Product");
      System.out.println("2) Create Perishable Product");
      System.out.println("3) Edit Product by SKU");
      System.out.println("4) Delete Product by SKU");
      System.out.println("5) Display Product by SKU");
      System.out.println("6) Display all Products");
      System.out.println("7) Exit");
      System.out.println("Enter your choice:");


    }




  }
}
