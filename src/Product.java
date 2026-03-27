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

  /*Build getters and setters for each property defined for the Product parent class*/
  /*get productID, for getters ensure return type matches property*/

  /*set product ID and so on, for setters ensure return type is void*/



  /*Build a toString method to display the details of a product in a non-linear format*/




}
