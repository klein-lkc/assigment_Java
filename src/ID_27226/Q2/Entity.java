package ID_27226.Q2;

import java.time.LocalDate;

public class Entity {
    private int id;
    LocalDate createdDate;
    LocalDate updatedDate;

    public Entity(int id, LocalDate createdDate, LocalDate updatedDate){
        if(id < 0 ){
            System.out.println("Invalid ID");
        }
         if (createdDate == null){
            System.out.println("Created Date is Null");
        }
         if (updatedDate == null){
            System.out.println("Updated Date is Null");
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
