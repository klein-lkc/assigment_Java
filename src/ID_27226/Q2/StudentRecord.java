package ID_27226.Q2;

import java.time.LocalDate;

public class StudentRecord extends Fee{

    public StudentRecord(int id, LocalDate createdDate, LocalDate updatedDate, String schoolName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String teacherName, String subject, String teacherEmail, String phone, String studuentName, int rollNumber, String grade, String contactNumber, String courseName, String courseCode, int creditHours, String examName, int maxMarks, LocalDate examDate, int obtainedMarks, String remarks, double tuitionFee, double examFee, double totalFee) throws schoolManagementException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email, departmentName, departmentCode, teacherName, subject, teacherEmail, phone, studuentName, rollNumber, grade, contactNumber, courseName, courseCode, creditHours, examName, maxMarks, examDate, obtainedMarks, remarks, tuitionFee, examFee, totalFee);

    }
    public double calculateAverageMarks() throws schoolManagementException {
        double averageMarks = (getObtainedMarks()/getMaxMarks())*100;
        return averageMarks;
    }

    @Override
    public double getTotalFee() {
        setTotalFee(getExamFee()+getTuitionFee());
        return super.getTotalFee();
    }
}
