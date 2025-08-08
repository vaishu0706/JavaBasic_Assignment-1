import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		int num = sc.nextInt();

		if(num%7==0) {
			System.out.println(num+" divisible by 7");

		} else {
			System.out.println(num+" not divisible by 7");
		}
	}
}
