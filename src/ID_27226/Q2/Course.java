package ID_27226.Q2;

import java.time.LocalDate;

public class Course extends Student {
    private String courseName;
    private String courseCode;
    private int creditHours;

    public Course(int id, LocalDate createdDate, LocalDate updatedDate, String schoolName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String teacherName, String subject, String teacherEmail, String phone, String studuentName, int rollNumber, String grade, String contactNumber, String courseName, String courseCode, int creditHours) throws schoolManagementException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email, departmentName, departmentCode, teacherName, subject, teacherEmail, phone, studuentName, rollNumber, grade, contactNumber);
        if (creditHours < 0){
            throw new schoolManagementException("Invalid credit hours");
        }
        if (!courseName.matches("^[a-zA-Z ]*$")) {
            throw new schoolManagementException("Invalid course name");
        }
        if (!courseCode.matches("^[a-zA-Z0-9]*$") || courseCode.length()<3) {
            throw new schoolManagementException("Invalid course code");
        }

        this.courseName = courseName;
        this.courseCode = courseCode;
        this.creditHours = creditHours;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public int getCreditHours() {
        return creditHours;
    }

    public void setCreditHours(int creditHours) {
        this.creditHours = creditHours;
    }
}
