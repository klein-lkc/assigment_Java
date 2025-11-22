package ID_27226.Q10;

import java.time.LocalDate;

public class Invoice extends Shipping {
        private double totalAmount;

    public Invoice(int id, LocalDate createdDate, LocalDate updatedDate, String storeName, String address, String email, String categoryName, String categoryCode, String productName, String productCode, double price, String customerName, String contactNumber, String addressLine, LocalDate orderDate, String orderId, String paymentMethod, String paymentStatus, String shippingAddress, double shippingCost, double totalAmount) throws shoppingException {
        super(id, createdDate, updatedDate, storeName, address, email, categoryName, categoryCode, productName, productCode, price, customerName, contactNumber, addressLine, orderDate, orderId, paymentMethod, paymentStatus, shippingAddress, shippingCost);
        if(totalAmount <= 0)
            throw new shoppingException("Total amount must be greater than 0");
        this.totalAmount = totalAmount;
    }

    public double calculateTotalAmount() {
            return getPrice() + getShippingCost();
        }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}


