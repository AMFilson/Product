import java.lang.reflect.Array;

public class Product {

  /*
  * Name: Product
  * Author:Andrew Filson
  * Date: Mar 27th 2026
  * Desc: A product class which is a parent class that holds the core fields every product has
  */

  /*Define properties based upon UML diagram then define functions, getters, & setters*/
  private int productId;
  private String name;
  /*added unit cost*/
  private double unitCost;
  private double price;
  private int quantity;
  private int quantityNeeded;
  /*name change to better reflect requirements*/
  private String notes;

  /*A constructor for the Product class to produce objects from it with these basic properties*/
  public Product (int productId, String name, double unitCost, double price,
                  int quantity, int quantityNeeded, String notes){
    this.productId = productId;
    this.name = name;
    this.unitCost = unitCost;
    this.price = price;
    this.quantity = quantity;
    this.quantityNeeded = quantityNeeded;
    this.notes = notes;
  }

  /*Build getters and setters for each property defined for the Product parent class*/
  /*get productID, for getters ensure return type matches property*/

  public int getProductId() {
    return productId;
  }
  /*set product ID and so on, for setters ensure return type is void*/

  public void setProductId(int productId) {
    this.productId = productId;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public double getUnitCost() {
    return unitCost;
  }

  public void setUnitCost(double unitCost) {
    if (unitCost >= 0) {
      this.unitCost = unitCost;
    } else {
      throw new IllegalArgumentException("Invalid Unit Cost: must be 0 or greater");
    }
  }

  public double getPrice() {
    return price;
  }
  public void setPrice(double price) {
    this.price = price;
    if (price >= 0) {
      this.price = price;
    } else {
      throw new IllegalArgumentException("Invalid Price: must be 0 or greater");
    }
  }

  public int getQuantity() {
    return quantity;
  }
  public void setQuantity(int quantity) {
    if (quantity >= 0) {
      this.quantity = quantity;
    } else  {
      throw new IllegalArgumentException("Invalid Quantity: must be 0 or greater");
    }
  }

  public int getQuantityNeeded() {
    return quantityNeeded;
  }

  public void setQuantityNeeded(int quantityNeeded) {
    if (quantityNeeded >= 0) {
      this.quantityNeeded = quantityNeeded;
    } else {
      throw new IllegalArgumentException("Invalid Quantity Needed: must be 0 or greater");
    }
  }

  public String getNotes() {
    return notes;
  }
  public void setNotes(String notes) {
    this.notes = notes;
  }

  /*Build a toString method to display the details of a product in a non-linear format*/
  /*had to rename toString to display info to avoid any conflicts with java libraries*/
  public void displayInfo(){
    System.out.printf("SKU: %d \n", getProductId());
    System.out.printf("Product Name: %s \n", getName());
    System.out.printf("Unit Cost: $%.2f \n", getUnitCost());
    System.out.printf("Sale Price: $%.2f \n", getPrice());
    System.out.printf("Quantity on Hand: %d \n", getQuantity());
    System.out.printf("Quantity Needed: %d \n", getQuantityNeeded());
    System.out.printf("Special Instructions: %s \n", getNotes());
  }




}
