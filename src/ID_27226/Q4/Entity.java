package ID_27226.Q4;

import java.time.LocalDate;

public class Entity {
    private int id;
    LocalDate createDate;
    LocalDate updateDate;

    public Entity(int id, LocalDate createDate, LocalDate updateDate) throws hotelsManagementException{
        if(id < 0 || createDate == null || updateDate == null){
            throw new hotelsManagementException("invalid input");
        }
        this.id = id;
        this.createDate = createDate;
        this.updateDate = updateDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getCreateDate() {
        return createDate;
    }

    public void setCreateDate(LocalDate createDate) {
        this.createDate = createDate;
    }

    public LocalDate getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(LocalDate updateDate) {
        this.updateDate = updateDate;
    }
}
