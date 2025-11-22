package ID_27226.Q3;

import java.time.LocalDate;

public class Department extends Company{
    private String departmentName;
    private String departmentCode;

    public Department(int id, LocalDate createdDate, LocalDate updatedDate, String companyName, String address, String phoneNumber, String email, String departmentName, String departmentCode) throws EmployeeException {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, email);
        if(departmentCode.length()<3 || !departmentCode.matches("^[a-zA-Z0-9]*$")){
            throw new EmployeeException("invalid input");
        }
        if(departmentName==null || !departmentName.matches("^[a-zA-Z]*$")){
            throw new EmployeeException("invalid input");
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
