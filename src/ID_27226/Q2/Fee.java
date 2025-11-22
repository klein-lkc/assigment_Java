package ID_27226.Q2;

import java.time.LocalDate;

public class Fee extends Result{
    private double tuitionFee;
    private double examFee;
    private double totalFee;

    public Fee(int id, LocalDate createdDate, LocalDate updatedDate, String schoolName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String teacherName, String subject, String teacherEmail, String phone, String studuentName, int rollNumber, String grade, String contactNumber, String courseName, String courseCode, int creditHours, String examName, int maxMarks, LocalDate examDate, int obtainedMarks, String remarks, double tuitionFee, double examFee, double totalFee) throws schoolManagementException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email, departmentName, departmentCode, teacherName, subject, teacherEmail, phone, studuentName, rollNumber, grade, contactNumber, courseName, courseCode, creditHours, examName, maxMarks, examDate, obtainedMarks, remarks);
        if(tuitionFee<0 && examFee<0 && totalFee<0)
            throw new schoolManagementException("Invalid tuition fee or exam fee or totalFee");
        this.tuitionFee = tuitionFee;
        this.examFee = examFee;
        this.totalFee = totalFee;
    }

    public double getTuitionFee() {
        return tuitionFee;
    }

    public void setTuitionFee(double tuitionFee) {
        this.tuitionFee = tuitionFee;
    }

    public double getExamFee() {
        return examFee;
    }

    public void setExamFee(double examFee) {
        this.examFee = examFee;
    }

    public double getTotalFee() {
        return totalFee;
    }

    public void setTotalFee(double totalFee) {
        this.totalFee = totalFee;
    }
}
