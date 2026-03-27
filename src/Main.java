import java.util.ArrayList;
import java.util.Scanner;

public class Main {

  /*
   * Name: Main
   * Author:Andrew Filson
   * Date: Mar 27th 2026
   * Desc: a simulated Store cataloguing system where all objects are created and tested
   */



  public static void main(String[] args) {
    Scanner universalInput = new Scanner(System.in);
    /*Testing code will be placed here. It will be replaced with the full code later for the program*/

    /*A while loop starts the program until it is cancelled
    * It will display a main menu that allows the user to create,edit,remove or display products
    * Each menu item will lead to a function that will either be kept in main or a different file
    * (They will be in main for now) */
    boolean startProgram = true;
    int menuChoice;
    /*for storing created products to display and find*/
    ArrayList<String> productsCreated = new ArrayList<>();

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

      String needInput = universalInput.nextLine();

      try {
        menuChoice = Integer.parseInt(needInput);

        switch (menuChoice) {
          case 1:
            System.out.println("Please enter in the ProductID / SKU: ");
            int productIDConfirm;
            String productID = universalInput.nextLine();
            try {
              productIDConfirm = Integer.parseInt(productID);
              System.out.println("Please enter in the Product Name: ");
              String productName = universalInput.nextLine();
              System.out.println("Please enter in the Product UnitCost: ");
              double productUnitCost = universalInput.nextDouble();
              System.out.println("Please enter in the Product Price: ");
              double productPrice = universalInput.nextDouble();
              System.out.println("Please enter in the Product Quantity in-store: ");
              int productQuantity = universalInput.nextInt();
              System.out.println("Please enter in the Product Order Quantity: ");
              int orderQuantity = universalInput.nextInt();
            } catch (NumberFormatException e) {
              System.out.println("Error: Invalid input. Please enter a valid sequence of whole numbers.");
            }

        }
      } catch (NumberFormatException e) {
        System.out.println("Error: Invalid input. Please enter a valid whole number.");
      }
    }




  }
}
