package testDude;

public class dataTypes {

	public static void main(String[] args) {
		 // 1. Declare variables of different data types
        int age = 30;
        double salary = 45000.75;
        char grade = 'A';
        boolean isEmployed = true;
        String name = "Meeran";

        // 2. Perform basic arithmetic operations
        int bonus = 5000;
        int totalIncome = age + bonus; // addition
        double yearlySalary = salary * 12; // multiplication
        double tax = salary * 0.1; // 10% tax
        double netSalary = salary - tax; // subtraction

        // 3. Concatenate strings
        String greeting = "Hello, " + name + "! Welcome to the Java world.";

        // 4. Display the results
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
        System.out.println("Employed: " + isEmployed);
        System.out.println("Monthly Salary: ₹" + salary);
        System.out.println("Bonus: ₹" + bonus);
        System.out.println("Total Income (Age + Bonus): " + totalIncome);
        System.out.println("Yearly Salary: ₹" + yearlySalary);
        System.out.println("Tax (10%): ₹" + tax);
        System.out.println("Net Monthly Salary after Tax: ₹" + netSalary);
        System.out.println(greeting);



	}

}
