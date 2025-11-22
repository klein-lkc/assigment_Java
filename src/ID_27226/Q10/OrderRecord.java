package ID_27226.Q10;

import java.time.LocalDate;

public final class OrderRecord extends Invoice {

    public OrderRecord(int id, LocalDate createdDate, LocalDate updatedDate, String storeName, String address, String email, String categoryName, String categoryCode, String productName, String productCode, double price, String customerName, String contactNumber, String addressLine, LocalDate orderDate, String orderId, String paymentMethod, String paymentStatus, String shippingAddress, double shippingCost, double totalAmount) throws shoppingException {
        super(id, createdDate, updatedDate, storeName, address, email, categoryName, categoryCode, productName, productCode, price, customerName, contactNumber, addressLine, orderDate, orderId, paymentMethod, paymentStatus, shippingAddress, shippingCost, totalAmount);
    }
}


