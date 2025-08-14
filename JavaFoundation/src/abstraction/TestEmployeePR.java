package abstraction;

public class TestEmployeePR {
	public static void main(String[] args) {
		FullTimeEmployee e1 = new FullTimeEmployee("Vandana", 101, 60000);
		PartTimeEmployee p1= new PartTimeEmployee("Eswar", 102, 80, 500);

        e1.downloadPayslip();
        System.out.println("Salary: " + e1.calculateSalary());
        System.out.println();
        
        p1.downloadPayslip();
        System.out.println("Salary: " + p1.calculateSalary());
        System.out.println();
        }

}
