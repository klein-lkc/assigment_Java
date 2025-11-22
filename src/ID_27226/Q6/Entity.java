package ID_27226.Q6;

import java.time.LocalDate;

    public class Entity {
        private int id;
        private LocalDate createdDate;
        private LocalDate updatedDate;

        public Entity(int id, LocalDate createdDate, LocalDate updatedDate) throws bankingException {
            if (id <= 0) throw new bankingException("ID must be greater than 0");

            this.id = id;
            this.createdDate = createdDate;
            this.updatedDate = updatedDate;
        }
    }


