package ID_27226.Q2;

import java.time.LocalDate;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) throws schoolManagementException {
        Scanner lkc=new Scanner(System.in);

        System.out.println("\nIf you enter an incorrect value, you will have to start over from the beginning, so be careful what you enter.");
        System.out.println("We'll show you at the end where you made the mistake.");
        System.out.println("best wishes\n");

        System.out.println("Enter entity ID: ");
        int id=lkc.nextInt();
        lkc.nextLine();
        LocalDate createdDate=LocalDate.now();
        LocalDate updatedDate=LocalDate.now();

// Input School
        System.out.println("Enter School Name: ");
        String nameSchool=lkc.nextLine();
        System.out.println("Enter Address: ");
        String schAddress=lkc.nextLine();
        System.out.println("Enter Phone Number: ");
        String schNumber=lkc.nextLine();
        System.out.println("Enter Email: ");
        String schEmail=lkc.nextLine();

// input department
        System.out.println("enter department name: ");
        String deptName=lkc.nextLine();
        System.out.println("enter department code: ");
        String deptCode=lkc.nextLine();

//  input teacher
        System.out.println("enter teacher name: ");
        String nameTeacher=lkc.nextLine();
        System.out.println("enter what teacher teaches: ");
        String subjectName=lkc.nextLine();
        System.out.println("enter what teacher Email: ");
        String emailTeacher=lkc.nextLine();
        System.out.println("enter teacher phone number: ");
        String phoneTeacher=lkc.nextLine();

// input Student
        System.out.println("enter Student name: ");
        String stuName=lkc.nextLine();
        System.out.println("enter roll number: ");
        int roll_Number=lkc.nextInt();
        lkc.nextLine();
        System.out.println("enter student grade: ");
        String gra=lkc.nextLine();
        System.out.println("enter contact of student: ");
        String contactNo=lkc.nextLine();

// input course
        System.out.println("enter course name: ");
        String course_name=lkc.nextLine();
        System.out.println("enter course code: ");
        String course_code=lkc.nextLine();
        System.out.println("enter credit hours: ");
        int credit_hours=lkc.nextInt();
        lkc.nextLine();

// input Exam
        System.out.println("enter exam Name: ");
        String nameExam=lkc.nextLine();
        System.out.println("enter Max marks of exam: ");
        int maxMarks=lkc.nextInt();
        LocalDate examDate=LocalDate.now();

// input Result
        System.out.println("enter obtained marks: ");
        int obtained_Marks=lkc.nextInt();
        lkc.nextLine();
        System.out.println("enter Remarks: ");
        String R_remarks=lkc.nextLine();

// input Fee
        System.out.println("enter tuition FEE: ");
        double fee=lkc.nextDouble();
        System.out.println("enter exam Fee: ");
        double exam_Fee=lkc.nextDouble();

        double total_fee=fee+exam_Fee;

        StudentRecord record= new StudentRecord(id,createdDate,updatedDate,nameSchool,schAddress,schNumber,schEmail,deptName,deptCode,nameTeacher,subjectName,emailTeacher,phoneTeacher,stuName,roll_Number,gra,contactNo,course_name,course_code,credit_hours,nameExam,maxMarks,examDate,obtained_Marks,R_remarks,fee,exam_Fee,total_fee);

        System.out.println("OUTPUT Q2| ID : 27226\n");
        System.out.println("------STUDENT RECORD------");
        System.out.println("DATE: "+createdDate);
        System.out.println("Entity ID: "+id);
        System.out.println("School Name: "+nameSchool);
        System.out.println("Address: "+schAddress);
        System.out.println("Phone Number: "+schNumber);
        System.out.println("Email: "+schEmail);
        System.out.println("Department Name: "+deptName);
        System.out.println("Department Code: "+deptCode);
        System.out.println("-----------------------------------------");
        System.out.println("Student Name: "+stuName);
        System.out.println("Roll Number: "+roll_Number);
        System.out.println("Contact number: "+contactNo);
        System.out.println("grade: "+gra);
        System.out.println("Credit Hours: "+credit_hours);
        System.out.println("obtained Marks: "+obtained_Marks);
        System.out.println("Remarks: "+R_remarks);
        System.out.println("----------------------------------------");
        System.out.println("tuition fee: "+fee);
        System.out.println("exam fee: "+exam_Fee);
        System.out.println("total_fee: "+total_fee);


    }
}