import java.util.*;
class Demo {

	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number:");
		int num = sc.nextInt();

		if(num>0) {
			System.out.println(num+ "is a positive number");
		} else if(num<0) {
			System.out.println(num+ "is negative number");
		} else {
			System.out.println(num+ "is not either positive or negative");
		}
	}
}
