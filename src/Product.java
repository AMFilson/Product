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
    this.unitCost = unitCost;
  }

  public double getPrice() {
    return price;
  }
  public void setPrice(double price) {
    this.price = price;
  }
  public int getQuantity() {
    return quantity;
  }
  public void setQuantity(int quantity) {
    this.quantity = quantity;
  }

  public int getQuantityNeeded() {
    return quantityNeeded;
  }

  public void setQuantityNeeded(int quantityNeeded) {
    this.quantityNeeded = quantityNeeded;
  }

  public String getNotes() {
    return notes;
  }
  public void setNotes(String notes) {
    this.notes = notes;
  }

  /*Build a toString method to display the details of a product in a non-linear format*/
  public String toString(){
    System.out.printf("SKU: %d \n", getProductId());
    System.out.printf("SKU: %s \n", getName());
    System.out.printf("SKU: %s \n", getPrice());
    System.out.printf("SKU: %s \n", getQuantity());
    System.out.printf("SKU: %s \n", getNotes());
  }




}
