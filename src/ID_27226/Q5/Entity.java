package ID_27226.Q5;
import java.time.LocalDate;

public class Entity {

        protected int id;
        protected LocalDate createdDate;
        protected LocalDate updatedDate;

        public Entity(int id, LocalDate createdDate, LocalDate updatedDate) throws vehicleRentalException {
            if (id <= 0)
                throw new vehicleRentalException("ID must be greater than 0");

            this.id = id;
            this.createdDate = createdDate;
            this.updatedDate = updatedDate;
        }
    }


