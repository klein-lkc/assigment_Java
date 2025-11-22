package ID_27226.Q3;

import java.util.Scanner;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) throws EmployeeException {
        Scanner lkc = new Scanner(System.in);

        System.out.println("\nIf you enter an incorrect value, you will have to start over from the beginning, so be careful what you enter.");
        System.out.println("We'll show you at the end where you made the mistake.");
        System.out.println("best wishes\n");

            System.out.println("Enter entity ID: ");
            int id_entity = lkc.nextInt();
            LocalDate createDate = LocalDate.now();
            LocalDate updateDate = LocalDate.now();

            lkc.nextLine();
            System.out.println("Enter company name: ");
            String company_Name = lkc.nextLine();
            System.out.println("Enter company Address: ");
            String company_Address = lkc.nextLine();
            System.out.println("enter company phone number: ");
            String company_number = lkc.nextLine();
            System.out.println("enter company email: ");
            String company_email = lkc.nextLine();
            //
            System.out.println("enter department name: ");
            String department = lkc.nextLine();
            System.out.println("enter department code: ");
            String department_code = lkc.nextLine();
            System.out.println("enter managerName: ");
            String manager_Name = lkc.nextLine();
            System.out.println("enter managerEmail: ");
            String manager_Email = lkc.nextLine();
            System.out.println("enter phone manager: ");
            String phone_manager = lkc.nextLine();
            System.out.println();

            //
            System.out.println("enter employeeName: ");
            String employee_Name = lkc.nextLine();
            System.out.println("enter employeeId: ");
            int employee_Id = lkc.nextInt();
            lkc.nextLine();
            System.out.println("enter designation: ");
            String designations = lkc.nextLine();
            System.out.println("enter contactNumber: ");
            String contact_number = lkc.nextLine();
        //
            System.out.println("enter totalDays: ");
            int total_Days = lkc.nextInt();
            System.out.println("enter presentDays: ");
            int present_Days = lkc.nextInt();
            System.out.println("enter leaveDays: ");
            int leave_Days = lkc.nextInt();
            //
            System.out.println("enter housingAllowance: ");
            double housing_Allowance = lkc.nextDouble();
            System.out.println("enter transportAllowance: ");
            double transport_Allowance = lkc.nextDouble();
            //
            System.out.println("enter taxDeduction: ");
            double tax_Deduction = lkc.nextDouble();
            System.out.println("enter loanDeduction: ");
            double loan_Deduction = lkc.nextDouble();

            //

            System.out.println("enter basicSalary: ");
            double basic_Salary = lkc.nextDouble();
            System.out.println("enter grossSalary: ");
            double gross_Salary = lkc.nextDouble();

            double net_Salary=0;

            payrollRecord record= new payrollRecord(id_entity,createDate,updateDate,company_Name,company_Address,company_number,company_email,department,department_code,manager_Name,manager_Email,phone_manager,employee_Name,employee_Id,designations,contact_number,total_Days,present_Days,leave_Days,housing_Allowance,transport_Allowance,tax_Deduction,loan_Deduction,basic_Salary,gross_Salary,net_Salary);
            double Allowances = housing_Allowance - transport_Allowance;
            double Deductions = loan_Deduction + tax_Deduction;
            lkc.nextLine();

        System.out.println("OUTPUT Q3| ID:27226");
            System.out.println("DATE : "+updateDate);
            System.out.println("EMPLOYEE_ID : "+employee_Id);
            System.out.println("EMPLOYEE_NAME : "+employee_Name);
            System.out.println("Designation : "+designations);
            System.out.println("CONTACT_NUMBER : "+contact_number);
            System.out.println("TOTAL DAYS : "+total_Days);
            System.out.println("PRESENT DAYS : "+present_Days);
            System.out.println("LEAVE DAYS : "+leave_Days);
            System.out.println("------------------------------------------------------------------");
            System.out.println("HOUSING ALLOWANCE : "+housing_Allowance);
            System.out.println("TRANSPORT ALLOWANCE : "+transport_Allowance);
            System.out.println("ALLOWANCES : "+Allowances);
            System.out.println("-------------------------------------------------------------------");
            System.out.println("TAX DEDUCTION : "+tax_Deduction);
            System.out.println("LOAN DEDUCTION : "+loan_Deduction);
            System.out.println("BASIS SALARY : "+basic_Salary);
            System.out.println("Deductions : "+Deductions);

            System.out.println("Net Salary : [" +(basic_Salary+Allowances-Deductions)+"]");


    }
}