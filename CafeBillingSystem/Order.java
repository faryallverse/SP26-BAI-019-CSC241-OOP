/**
 * Order.java
 * Represents a single-item order at the campus cafe.
 */
public class Order {

    private static final double DISCOUNT_THRESHOLD = 2000.0;
    private static final double DISCOUNT_RATE = 0.10;

    private String customerName;
    private String itemName;
    private int quantity;
    private double unitPrice;

    public Order(String customerName, String itemName, int quantity, double unitPrice) {
        this.customerName = customerName;
        this.itemName = itemName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getItemName() {
        return itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    /** Total before any discount (unitPrice x quantity). */
    public double calculateTotal() {
        return unitPrice * quantity;
    }

    /** 10% discount when total is Rs. 2,000 or more; otherwise zero. */
    public double calculateDiscount() {
        double total = calculateTotal();
        if (total >= DISCOUNT_THRESHOLD) {
            return total * DISCOUNT_RATE;
        }
        return 0.0;
    }

    /** Final payable amount after discount. */
    public double calculateFinalAmount() {
        return calculateTotal() - calculateDiscount();
    }

    @Override
    public String toString() {
        return "Order[customer=" + customerName
                + ", item=" + itemName
                + ", quantity=" + quantity
                + ", unitPrice=" + String.format("%.2f", unitPrice)
                + ", total=" + String.format("%.2f", calculateTotal()) + "]";
    }
}
