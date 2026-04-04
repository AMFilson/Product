import java.util.ArrayList;
import java.util.Scanner;

public class Main {

  /*
   * Name: Main
   * Author:Andrew Filson
   * Date: Mar 27th 2026
   * Desc: a simulated Store cataloguing system where all objects are created and
   * tested
   */

  public static Scanner universalInput = new Scanner(System.in);

  public static void main(String[] args) {

    /*
     * Testing code will be placed here. It will be replaced with the full code
     * later for the program
     */

    /*
     * A while loop starts the program until it is cancelled
     * It will display a main menu that allows the user to create,edit,remove or
     * display products
     * Each menu item will lead to a function that will either be kept in main or a
     * different file
     * (They will be in main for now)
     */
    boolean startProgram = true;
    int menuChoice;
    /* for storing created products to display and find */
    ArrayList<Product> productsCreated = new ArrayList<>();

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
          /*
           * What a freaking MESS this needs to be its own file because genuinely wtf is
           * this bro, this was not supposed to be this long
           * opted to avoid a series of nested while loops for this case, so I don't have to keep
           * scrolling to see the code
           */
          case 1:
            int productID = 0;
            boolean needInput2 = true;
            while (needInput2) {
              try {
                System.out.println("Please enter in the ProductID / SKU: ");
                productID = Integer.parseInt(universalInput.nextLine());
                needInput2 = false;
              } catch (NumberFormatException e) {
                System.out.println("Error: Invalid ID. Please enter a whole number.");
              }
            }

            System.out.println("Please enter in the Product Name: ");
            String productName = universalInput.nextLine();

            needInput2 = true;
            double productUnitCost = -1;
            while (needInput2) {
              try {
                System.out.println("Please enter in the Product Unit Cost (do not include $): ");
                productUnitCost = Double.parseDouble(universalInput.nextLine());
                if (productUnitCost >= 0) {
                  needInput2 = false;
                } else {
                  System.out.println("Error: Unit Cost must be 0 or greater.");
                }
              } catch (NumberFormatException e) {
                System.out.println("Error: Invalid number. Please enter a decimal or whole number.");
              }
            }

            needInput2 = true;
            double productPrice = -1;
            while (needInput2) {
              try {
                System.out.println("Please enter in the Product Price (do not include $): ");
                productPrice = Double.parseDouble(universalInput.nextLine());
                if (productPrice >= 0) {
                  needInput2 = false;
                } else {
                  System.out.println("Error: Price must be 0 or greater.");
                }
              } catch (NumberFormatException e) {
                System.out.println("Error: Invalid number. Please enter a decimal or whole number.");
              }
            }

            needInput2 = true;
            int productQuantity = -1;
            while (needInput2) {
              try {
                System.out.println("Please enter in the Product Quantity in-store (0 or greater): ");
                productQuantity = Integer.parseInt(universalInput.nextLine());
                if (productQuantity >= 0) {
                  needInput2 = false;
                } else {
                  System.out.println("Error: Quantity must be 0 or greater.");
                }
              } catch (NumberFormatException e) {
                System.out.println("Error: Invalid number. Please enter a whole number.");
              }
            }

            needInput2 = true;
            int orderQuantity = -1;
            while (needInput2) {
              try {
                System.out.println("Please enter in the Product Order Quantity (0 or greater): ");
                orderQuantity = Integer.parseInt(universalInput.nextLine());
                if (orderQuantity >= 0) {
                  needInput2 = false;
                } else {
                  System.out.println("Error: Order Quantity must be 0 or greater.");
                }
              } catch (NumberFormatException e) {
                System.out.println("Error: Invalid number. Please enter a whole number.");
              }
            }

            System.out.println("Please enter in any notes or instructions you may have: ");
            String notes = universalInput.nextLine();

            // Create the dynamic Product object
            Product newProduct = new Product(productID, productName, productUnitCost,
                productPrice, productQuantity, orderQuantity, notes);

            // Add to the list
            productsCreated.add(newProduct);
            System.out.println("\nProduct created successfully!");
            newProduct.displayInfo();
            System.out.println("Please press enter to return to the main menu");
            universalInput.nextLine();
            break;

          case 2:
            int productID2 = 0;
            boolean needInput3 = true;
            while (needInput3) {
              try {
                System.out.println("Please enter in the ProductID / SKU: ");
                productID = Integer.parseInt(universalInput.nextLine());
                needInput3 = false;
              } catch (NumberFormatException e) {
                System.out.println("Error: Invalid ID. Please enter a whole number.");
              }
            }

            System.out.println("Please enter in the Product Name: ");
            String productName2 = universalInput.nextLine();

            needInput3 = true;
            double productUnitCost2 = -1;
            while (needInput3) {
              try {
                System.out.println("Please enter in the Product Unit Cost (do not include $): ");
                productUnitCost2 = Double.parseDouble(universalInput.nextLine());
                if (productUnitCost2 >= 0) {
                  needInput3 = false;
                } else {
                  System.out.println("Error: Unit Cost must be 0 or greater.");
                }
              } catch (NumberFormatException e) {
                System.out.println("Error: Invalid number. Please enter a decimal or whole number.");
              }
            }

            needInput3 = true;
            double productPrice2 = -1;
            while (needInput3) {
              try {
                System.out.println("Please enter in the Product Price (do not include $): ");
                productPrice2 = Double.parseDouble(universalInput.nextLine());
                if (productPrice2 >= 0) {
                  needInput3 = false;
                } else {
                  System.out.println("Error: Price must be 0 or greater.");
                }
              } catch (NumberFormatException e) {
                System.out.println("Error: Invalid number. Please enter a decimal or whole number.");
              }
            }

            needInput3 = true;
            int productQuantity2 = -1;
            while (needInput3) {
              try {
                System.out.println("Please enter in the Product Quantity in-store (0 or greater): ");
                productQuantity2 = Integer.parseInt(universalInput.nextLine());
                if (productQuantity2 >= 0) {
                  needInput3 = false;
                } else {
                  System.out.println("Error: Quantity must be 0 or greater.");
                }
              } catch (NumberFormatException e) {
                System.out.println("Error: Invalid number. Please enter a whole number.");
              }
            }

            needInput3 = true;
            int orderQuantity2 = -1;
            while (needInput3) {
              try {
                System.out.println("Please enter in the Product Order Quantity (0 or greater): ");
                orderQuantity2 = Integer.parseInt(universalInput.nextLine());
                if (orderQuantity2 >= 0) {
                  needInput3 = false;
                } else {
                  System.out.println("Error: Order Quantity must be 0 or greater.");
                }
              } catch (NumberFormatException e) {
                System.out.println("Error: Invalid number. Please enter a whole number.");
              }
            }


            System.out.println("Please enter in any notes or instructions you may have: ");
            String notes2 = universalInput.nextLine();

            System.out.println("Please enter in the expiry date as string or numbers: ");
            String expiryDate = universalInput.nextLine();

            // Create the dynamic Product object
            PerishableProduct newPerishableProduct = new PerishableProduct(productID2, productName2, productUnitCost2,
                productPrice2, productQuantity2, orderQuantity2, notes2, expiryDate);

            // Add to the list
            productsCreated.add(newPerishableProduct);
            System.out.println("\nProduct created successfully!");
            newPerishableProduct.displayInfo();

            System.out.println("Please press enter to return to the main menu");
            universalInput.nextLine();
            break;

          case 6:
            displayAllProducts(productsCreated);
            System.out.println("Please press enter to return to the main menu");
            universalInput.nextLine();
            break;

          case 7:
            System.out.println("Ending Program...");
            System.exit(0);

          default:
            break;

        }
      } catch (NumberFormatException e) {
        System.out.println("Error: Invalid input. Please enter a valid whole number.");
      }
    }

  }

  /* Function to display all items in the arraylist productsCreated */
  public static void displayAllProducts(ArrayList<Product> products) {
    if (products.isEmpty()) {
      System.out.println("\nNo products available to show, please create a product then try again");
    } else {
      System.out.println("\n--- Current Inventory ---");
      for (Product eachElement : products) {
        eachElement.displayInfo();
        System.out.println("-------------------------");
      }
    }
  }
}
