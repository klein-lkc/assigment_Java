package ID_27226.Q10;

    import java.time.LocalDate;

    public class Order extends Customer {
        private LocalDate orderDate;
        private String orderId;

        public Order(int id, LocalDate createdDate, LocalDate updatedDate, String storeName, String address, String email, String categoryName, String categoryCode, String productName, String productCode, double price, String customerName, String contactNumber, String addressLine, LocalDate orderDate, String orderId) throws shoppingException {
            super(id, createdDate, updatedDate, storeName, address, email, categoryName, categoryCode, productName, productCode, price, customerName, contactNumber, addressLine);
            if (orderId == null || orderId.isEmpty())
                throw new shoppingException("Order ID cannot be empty");
            this.orderDate = orderDate;
            this.orderId = orderId;
        }

        public LocalDate getOrderDate() {
            return orderDate;
        }

        public void setOrderDate(LocalDate orderDate) {
            this.orderDate = orderDate;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }
    }

