import java.util.*;
class code {
	public static void main(String[]args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number:");
		int num = sc.nextInt();

		if(num%2==1 && num>10) {
			System.out.println(num+" is odd and greater than 10");

		} else if(num%2==0 && num==10) {
			System.out.println(num+" is even and equal to 10");

		} else if(num%2==1 && num==10) {
			System.out.println(num+" is odd and equal to 10");

		} else if(num%2==1 && num<10) {
			System.out.println(num+" is odd and less than 10");

		} else if(num%2==0 && num>10) {
			System.out.println(num+" is even and greater than 10");

		} else {
			System.out.println(num+" is even and less than 10");
		}
	}
}
