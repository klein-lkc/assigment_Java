package ID_27226.Q10;


    import java.time.LocalDate;

    public class Store extends Entity {
        private String storeName;
        private String address;
        private String email;


        public Store(int id, LocalDate createdDate, LocalDate updatedDate, String storeName, String address, String email) throws shoppingException {
            super(id, createdDate, updatedDate);
            if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@gmail\\.com$"))
                throw new shoppingException("Invalid store email");
            if (storeName == null || !storeName.matches("^[a-zA-Z]*$"))
                throw new shoppingException("Invalid store name");
            if (address == null || !address.matches("^[a-zA-Z]*$"))
                throw new shoppingException("Invalid address");
            this.storeName = storeName;
            this.address = address;
            this.email = email;
        }

        public String getStoreName() {
            return storeName;
        }

        public void setStoreName(String storeName) {
            this.storeName = storeName;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }
    }


