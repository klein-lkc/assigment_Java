package ID_27226.Q2;

import java.time.LocalDate;

public class Student extends Teacher {
    private String studuentName;
    private int rollNumber;
    private String grade;
    private String contactNumber;

    public Student(int id, LocalDate createdDate, LocalDate updatedDate, String schoolName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String teacherName, String subject, String teacherEmail, String phone, String studuentName, int rollNumber, String grade, String contactNumber) throws schoolManagementException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email, departmentName, departmentCode, teacherName, subject, teacherEmail, phone);
        if (rollNumber < 0){
            throw new schoolManagementException("Invalid roll number or grade");
        }
        if(grade == null || !(grade.equalsIgnoreCase("A") || grade.equalsIgnoreCase("B") || grade.equalsIgnoreCase("C") || grade.equalsIgnoreCase("D") || grade.equalsIgnoreCase("E") || grade.equalsIgnoreCase("F"))){
            throw new schoolManagementException("Invalid grade");
        }
        if (!contactNumber.matches("^[0-9]{10}$") && !contactNumber.startsWith("07")){}
        this.studuentName = studuentName;
        this.rollNumber = rollNumber;
        this.grade = grade;
        this.contactNumber = contactNumber;
    }

    public String getStuduentName() {
        return studuentName;
    }

    public void setStuduentName(String studuentName) {
        this.studuentName = studuentName;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }


    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }
}
