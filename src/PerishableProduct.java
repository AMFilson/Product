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

  //Getter for expiry date
  public String getExpiryDate() {
    return ExpiryDate;
  }
  //Setter for expiry date
  public void setExpiryDate(String expiryDate) {
    this.ExpiryDate = expiryDate;
  }

  @Override
  public void displayInfo() {
    {
      System.out.printf("SKU: %d \n", getProductId());
      System.out.printf("Product Name: %s \n", getName());
      System.out.printf("Unit Cost: $%.2f \n", getUnitCost());
      System.out.printf("Sale Price: $%.2f \n", getPrice());
      System.out.printf("Quantity on Hand: %d \n", getQuantity());
      System.out.printf("Quantity Needed: %d \n", getQuantityNeeded());
      System.out.printf("Special Instructions: %s \n", getNotes());
      System.out.printf("Expiry Date: %s", getExpiryDate());
    }
  }

}
