package ID_27226.Q1;

import java.time.LocalDate;

public class Entity {
    private int id;
   private LocalDate createdDate;
    private LocalDate updatedDate;

    public Entity(int id, LocalDate createdDate, LocalDate updatedDate)
      throws  hopitalDataException{
        if(id <= 0 || createdDate == null || updatedDate == null ){
        throw new hopitalDataException("invalid information");
            }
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
