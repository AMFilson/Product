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
  private double price;
  private int quantity;
  private String category;

  /*A constructor for the Product class to produce objects from it with these basic properties*/
  public Product (int productId, String name, double price, int quantity, String category){
    this.productId = productId;
    this.name = name;
    this.price = price;
    this.quantity = quantity;
    this.category = category;
  }


}
