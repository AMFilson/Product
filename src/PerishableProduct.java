public class PerishableProduct extends Product {

  /*
   * Name: PerishableProduct
   * Author:Andrew Filson
   * Date: Mar 27th 2026
   * Desc: a child class of the Product class for perishable items
   */

  private String ExpiryDate;

  // A constructor for Perishable Product
  public PerishableProduct(int productId, String name, double unitCost, double price,
                           int quantity, int quantityNeeded, String notes, String expiryDate) {
    super(productId, name, unitCost, price, quantity, quantityNeeded, notes);
    this.ExpiryDate = expiryDate;
  }

}
