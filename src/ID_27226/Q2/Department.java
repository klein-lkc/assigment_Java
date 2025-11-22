package ID_27226.Q2;

import java.time.LocalDate;

public class Department extends School{
    private String departmentName;
    private String departmentCode;

    public Department(int id, LocalDate createdDate, LocalDate updatedDate, String schoolName, String address, String phoneNumber, String email, String departmentName, String departmentCode) throws schoolManagementException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email);
        if(!departmentName.matches("^[a-zA-Z ]*$")|| departmentCode.length() < 3) {
            throw new schoolManagementException("Invalid department name or department code");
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
