// Name: Afadu Francis Kwabena
// Student Id: 22482450
//Question number: 3

public class PayrollTest {
    private static void heading(String title) {
        System.out.println("\n========== " + title + " ==========");
    }

    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Abena Owusu", "E001", 4500),
            new HourlyEmployee("Yaw Darko", "E002", 25, 170),
            new CommissionEmployee("Efua Asante", "E003", 2000, 30000, 0.05),
            new Intern("Kwame Ofori", "E004")
        };

        heading("STAFF PAY (ID | Name | Role | Pay)");
        for (Employee e : staff) {
            System.out.println(e);
        }

        heading("TOTAL PAYROLL");
        System.out.printf("Total: GHS %.2f%n", Payroll.totalPayroll(staff));

        heading("BONUS FOR " + staff[0].getName().toUpperCase());
        System.out.printf("Default bonus (10%%): GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom bonus (15%%):  GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        heading("STAFF DETAILS");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}