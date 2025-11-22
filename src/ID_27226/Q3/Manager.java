package ID_27226.Q3;

import java.time.LocalDate;

public class Manager extends Department{
    private String  managerName;
    private String managerEmail;
    private String phone;

    public Manager(int id, LocalDate createdDate, LocalDate updatedDate, String companyName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String managerName, String managerEmail, String phone) throws EmployeeException {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, email, departmentName, departmentCode);
        if(managerName==null || managerName.isEmpty() || !managerEmail.matches("^[a-zA-Z0-9._-]+@gmail\\.com$"))
            throw new EmployeeException("invalid input");
        if ( !phone.matches("^[0-9]{10}") || !phoneNumber.startsWith("07"))
            throw new EmployeeException("invalid input");
        this.managerName = managerName;
        this.managerEmail = managerEmail;
        this.phone = phone;
    }

    public String getManagerName() {
        return managerName;
    }

    public void setManagerName(String managerName) {
        this.managerName = managerName;
    }

    public String getManagerEmail() {
        return managerEmail;
    }

    public void setManagerEmail(String managerEmail) {
        this.managerEmail = managerEmail;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
