import java.util.Arrays;
import java.util.Scanner;

public class Main
{

	public static boolean isEven(int n) {
        return n % 2 == 0;
	}

	public static int add(int a, int b) {
		return a+b;
	}

	public static boolean isPrime(int x) {
		if(x <= 1) return false;
		else {
			for (int i = 2; i * i <= x; i++) {
				if (x % i == 0) return false;
			}
			return true;
		}
	}

	public static int factorial(int x) {
		int res = 1;
		if(x == 0) {
			return 1;
		}

		for(int i=1; i<=x; i++){
			res *= i;
		}

		return res;
	}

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
		System.out.print("Enter input digit: ");
		int a = sc.nextInt(); // next(), nextLine(), nextDouble(), nextBoolean()
		System.out.println("Your input: " + a);

		// 3: Even/Odd
		System.out.print("Enter digit: ");
		int b = sc.nextInt();
		System.out.println("Even: " + isEven(b));

		// 4. Largest
		int[] arr = {5,4,10,8,12,6,65,44};
		int largest = arr[0];
		for(int x : arr) {
			if(x >= largest) largest = x;
		}
		System.out.println("Largest: " + largest);

		// Sum of first n numbers
		int sum = 0;
		System.out.println("First how many elements' sum: ");
		int n = sc.nextInt();
		for(int i=0; i<n; i++){
			sum += arr[i];
		}
		System.out.println("Sum of first " + n + " numbers is: " + sum);

		// Calling add()
		int p=4, q=9;
		System.out.println("Sum is: " + add(p,q));

		// Prime
		System.out.println("Enter number to check prime or not: ");
		int c = sc.nextInt();
		System.out.println("Prime: " + isPrime(c));

		// Factorial
		System.out.println("Factorial of 5: " + factorial(5));

		// Array I/O
		System.out.println("Array size: ");
		int e = sc.nextInt();
		int[] arr2 = new int[e];

		for(int i=0; i<e; i++){
			System.out.println("Element " + i + ":");
			arr2[i] = sc.nextInt();
		}
		int max = arr2[0];
		for(int i : arr2){
			System.out.print(i + " ");
			if(max < i) max = i;
		}
		System.out.println("\nMax: " + max);

		// Reverse array (with extra array)
		int[] reverseArr = new int[e];
		for(int i=0; i<e; i++) {
			reverseArr[i] = arr2[e-1-i];
		}
		for(int i : reverseArr){
			System.out.print(i + " ");
		}

		// Reverse without extra array
		int start = 0, end = e-1;
		while (start < end) {
			int temp = arr2[start];
			arr2[start] = arr2[end];
			arr2[end] = temp;

			start++;
			end--;
		}
		System.out.println("W/o extra array: ");
		for(int i : arr2) {
			System.out.print(i + " ");
		}

		// Count even, odd
		int evenCount = 0, oddCount = 0;
		for (int i : arr2) {
			if(i%2 == 0) evenCount+=1;
			else oddCount+=1;
		}
		System.out.println("Even: " + evenCount + ", Odd: " + oddCount);
	}
}