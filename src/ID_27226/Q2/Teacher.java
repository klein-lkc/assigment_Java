package ID_27226.Q2;

import java.time.LocalDate;

public class Teacher extends Department {
    private String teacherName;
    private String Subject;
    private String teacherEmail;
    private String Phone;

    public Teacher(int id, LocalDate createdDate, LocalDate updatedDate, String schoolName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String teacherName, String subject, String teacherEmail, String phone) throws schoolManagementException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email, departmentName, departmentCode);
        if (!teacherEmail.matches("^[a-zA-Z0-9._-]+@gmail\\.com$") || subject.isEmpty()) {
            throw new schoolManagementException("Invalid email or subject");
        }
        if (!phone.matches("^[0-9]{10}$") && !phone.startsWith("07")) {
            throw new schoolManagementException("Invalid phone number");
        }
        this.teacherName = teacherName;
        Subject = subject;
        this.teacherEmail = teacherEmail;
        Phone = phone;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }

    public String getSubject() {
        return Subject;
    }

    public void setSubject(String subject) {
        Subject = subject;
    }

    public String getTeacherEmail() {
        return teacherEmail;
    }

    public void setTeacherEmail(String teacherEmail) {
        this.teacherEmail = teacherEmail;
    }

    public String getPhone() {
        return Phone;
    }

    public void setPhone(String phone) {
        Phone = phone;
    }
}
