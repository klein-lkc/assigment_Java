package ID_27226.Q8;

    import java.time.LocalDate;

    public class Entity {
        protected int id;
        protected LocalDate createdDate;
        protected LocalDate updatedDate;

        public Entity(int id, LocalDate createdDate, LocalDate updatedDate) throws libraryException {
            if (id <= 0) throw new libraryException("ID must be greater than 0");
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


