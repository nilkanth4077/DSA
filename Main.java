import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {

		// 1
		System.out.println("Hello from java");
		int age = 23;
		double salary = 45000.5;
		char grade = 'A';
		boolean isEmployed = true;
		System.out.println("Age: " + age + " Salary: " + salary + " Grade: " + grade + " Employed: " + isEmployed);

		// 2: Input
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter integer: ");
		int a = sc.nextInt(); // next(), nextLine(), nextDouble(), nextBoolean()
		System.out.println("Your input: " + a);
	}
}