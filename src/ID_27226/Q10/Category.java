package ID_27226.Q10;

    import java.time.LocalDate;

    public class Category extends Store {
        private String categoryName;
        private String categoryCode;

        public Category(int id, LocalDate createdDate, LocalDate updatedDate, String storeName, String address, String email, String categoryName, String categoryCode) throws shoppingException {
            super(id, createdDate, updatedDate, storeName, address, email);
            if (categoryName == null || !categoryName.matches("^[a-zA-Z]*$") || categoryCode.length() < 3)
                throw new shoppingException("invalid input");
            this.categoryName = categoryName;
            this.categoryCode = categoryCode;
        }

        public String getCategoryName() {
            return categoryName;
        }

        public void setCategoryName(String categoryName) {
            this.categoryName = categoryName;
        }

        public String getCategoryCode() {
            return categoryCode;
        }

        public void setCategoryCode(String categoryCode) {
            this.categoryCode = categoryCode;
        }
    }


