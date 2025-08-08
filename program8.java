import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number");
		int num = sc.nextInt();

		if(num%2==0 && num%5==0 && num%10==0) {
			System.out.println(num+" divisible by 2,5,10");

		} else {
			System.out.println(num+" not divisible by 2,5,10");

		}
	}
}
