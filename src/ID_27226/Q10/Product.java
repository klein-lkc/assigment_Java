package ID_27226.Q10;

    import java.time.LocalDate;

    public class Product extends Category {
        private String productName;
        private String productCode;
        private double price;

        public Product(int id, LocalDate createdDate, LocalDate updatedDate, String storeName, String address, String email, String categoryName, String categoryCode, String productName, String productCode, double price) throws shoppingException {
            super(id, createdDate, updatedDate, storeName, address, email, categoryName, categoryCode);
            if (price <= 0 || !productCode.matches("^[a-zA-Z0-9]*$") || productName.isEmpty() || !productName.matches("^[a-zA-Z]"))
                throw new shoppingException("Product price must be greater than 0");
            this.productName = productName;
            this.productCode = productCode;
            this.price = price;
        }

        public String getProductName() {
            return productName;
        }

        public void setProductName(String productName) {
            this.productName = productName;
        }

        public String getProductCode() {
            return productCode;
        }

        public void setProductCode(String productCode) {
            this.productCode = productCode;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }
    }


