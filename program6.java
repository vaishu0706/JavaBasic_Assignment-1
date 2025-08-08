import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number:");
		int num = sc.nextInt();

		if(num%3==0 && num%7==0) {
			System.out.println(num+" divisible by 3 and 7");

		} else if(num%3==0) {
			System.out.println(num+" divisible by 3");

		} else if(num%7==0) {
			System.out.println(num+" divisible by 7");

		} else {
			System.out.println(num+" nor by 3 or 7");

		}
	}
}
