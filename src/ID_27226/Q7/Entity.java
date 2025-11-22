package ID_27226.Q7;
import java.time.LocalDate;

public class Entity {


        private int id;
        private LocalDate createdDate;
        private LocalDate updatedDate;

        public Entity(int id, LocalDate createdDate, LocalDate updatedDate) throws realEstateException {
            if (id <= 0)
                throw new realEstateException("ID must be greater than 0");

            this.id = id;
            this.createdDate = createdDate;
            this.updatedDate = updatedDate;
        }
    }


