package ID_27226.Q1;

import java.time.LocalDate;

public class Department extends Hospital {
   private String departmentName;
   private String departmentCode;

    public Department(int id, LocalDate createdDate, LocalDate updatedDate, String hospitalName, String address, String phoneNumber, String email, String departmentName, String departmentCode) throws hopitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email);
        if (!departmentCode.matches("^[a-zA-Z0-9]*$") && departmentCode.length()<3){
            throw new hopitalDataException("invalid department name or department code");
        }
        if (departmentName == null || !departmentName.matches("^[a-zA-Z]*$")){
            throw new hopitalDataException("invalid department name");
        }
        this.departmentName = departmentName;
        this.departmentCode = departmentCode;
    }



    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }
}
