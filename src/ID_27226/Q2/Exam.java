package ID_27226.Q2;

import java.time.LocalDate;

public class Exam extends Course {
    private String examName;
    private int maxMarks;
    LocalDate examDate;


    public Exam(int id, LocalDate createdDate, LocalDate updatedDate, String schoolName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String teacherName, String subject, String teacherEmail, String phone, String studuentName, int rollNumber, String grade, String contactNumber, String courseName, String courseCode, int creditHours, String examName, int maxMarks, LocalDate examDate) throws schoolManagementException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email, departmentName, departmentCode, teacherName, subject, teacherEmail, phone, studuentName, rollNumber, grade, contactNumber, courseName, courseCode, creditHours);
        if(maxMarks < 0)
            throw new schoolManagementException("Invalid max marks");
        if(examName == null || examName.matches("^[a-zA-Z]+$]"))
            throw new schoolManagementException("Invalid exam date");

        this.examName = examName;
        this.maxMarks = maxMarks;
        this.examDate = examDate;
    }

    public String getExamName() {
        return examName;
    }

    public void setExamName(String examName) {
        this.examName = examName;
    }

    public int getMaxMarks() {
        return maxMarks;
    }

    public void setMaxMarks(int maxMarks) {
        this.maxMarks = maxMarks;
    }

    public LocalDate getExamDate() {
        return examDate;
    }

    public void setExamDate(LocalDate examDate) {
        this.examDate = examDate;
    }
}
