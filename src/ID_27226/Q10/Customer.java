package ID_27226.Q10;

    import java.time.LocalDate;

    public class Customer extends Product {
        private String customerName;
        private String contactNumber;
        private String addressLine;

        public Customer(int id, LocalDate createdDate, LocalDate updatedDate, String storeName, String address, String email, String categoryName, String categoryCode, String productName, String productCode, double price, String customerName, String contactNumber, String addressLine) throws shoppingException {
            super(id, createdDate, updatedDate, storeName, address, email, categoryName, categoryCode, productName, productCode, price);
            if (!contactNumber.matches("^[0-9]{10}$") || !contactNumber.startsWith("07")  || customerName.isEmpty())
            throw new shoppingException("Customer name cannot be empty");
            this.customerName = customerName;
            this.contactNumber = contactNumber;
            this.addressLine = addressLine;
        }

        public String getCustomerName() {
            return customerName;
        }

        public void setCustomerName(String customerName) {
            this.customerName = customerName;
        }

        public String getContactNumber() {
            return contactNumber;
        }

        public void setContactNumber(String contactNumber) {
            this.contactNumber = contactNumber;
        }

        public String getAddressLine() {
            return addressLine;
        }

        public void setAddressLine(String addressLine) {
            this.addressLine = addressLine;
        }
    }


