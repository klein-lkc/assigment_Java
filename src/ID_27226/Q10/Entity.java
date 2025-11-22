package ID_27226.Q10;


    import java.time.LocalDate;

    public class Entity {
        private int id;
         LocalDate createdDate;
         LocalDate updatedDate;

        public Entity(int id, LocalDate createdDate, LocalDate updatedDate) throws shoppingException{
            if(id <= 0 )
                throw new shoppingException("id must be greater than 0");
            this.id = id;
            this.createdDate = createdDate;
            this.updatedDate = updatedDate;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public LocalDate getCreatedDate() {
            return createdDate;
        }

        public void setCreatedDate(LocalDate createdDate) {
            this.createdDate = createdDate;
        }

        public LocalDate getUpdatedDate() {
            return updatedDate;
        }

        public void setUpdatedDate(LocalDate updatedDate) {
            this.updatedDate = updatedDate;
        }
    }


