package ID_27226.Q10;

import java.time.LocalDate;

public class Shipping extends Payment {
        private String shippingAddress;
        private double shippingCost;

    public Shipping(int id, LocalDate createdDate, LocalDate updatedDate, String storeName, String address, String email, String categoryName, String categoryCode, String productName, String productCode, double price, String customerName, String contactNumber, String addressLine, LocalDate orderDate, String orderId, String paymentMethod, String paymentStatus, String shippingAddress, double shippingCost) throws shoppingException {
        super(id, createdDate, updatedDate, storeName, address, email, categoryName, categoryCode, productName, productCode, price, customerName, contactNumber, addressLine, orderDate, orderId, paymentMethod, paymentStatus);
        if (shippingAddress == null || !shippingAddress.matches("^[a-zA-Z]*$") || shippingCost<0) {
            throw new shoppingException("invalid ");
        }
        this.shippingAddress = shippingAddress;
        this.shippingCost = shippingCost;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public double getShippingCost() {
        return shippingCost;
    }

    public void setShippingCost(double shippingCost) {
        this.shippingCost = shippingCost;
    }
}


