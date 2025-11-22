package ID_27226.Q10;

    import java.time.LocalDate;

    public class Payment extends Order {
        private String paymentMethod;
        private String paymentStatus;

        public Payment(int id, LocalDate createdDate, LocalDate updatedDate, String storeName, String address, String email, String categoryName, String categoryCode, String productName, String productCode, double price, String customerName, String contactNumber, String addressLine, LocalDate orderDate, String orderId, String paymentMethod, String paymentStatus) throws shoppingException {
            super(id, createdDate, updatedDate, storeName, address, email, categoryName, categoryCode, productName, productCode, price, customerName, contactNumber, addressLine, orderDate, orderId);
            if ( paymentMethod.isEmpty() || !paymentMethod.matches("^[a-zA-Z]*$") )
                throw new shoppingException("Payment method cannot be empty");
            if (paymentStatus.isEmpty())
                throw new shoppingException("Payment status cannot be empty");
            this.paymentMethod = paymentMethod;
            this.paymentStatus = paymentStatus;
        }

        public String getPaymentMethod() {
            return paymentMethod;
        }

        public void setPaymentMethod(String paymentMethod) {
            this.paymentMethod = paymentMethod;
        }

        public String getPaymentStatus() {
            return paymentStatus;
        }

        public void setPaymentStatus(String paymentStatus) {
            this.paymentStatus = paymentStatus;
        }
    }


