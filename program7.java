import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number1");
		int num1 = sc.nextInt();

		System.out.println("Enetr number2");
		int num2 = sc.nextInt();

		if(num1>num2) {
			System.out.println(num1+" is max");

		} else {
			System.out.println(num2+" is max");
		}
	}
}
