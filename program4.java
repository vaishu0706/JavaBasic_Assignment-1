import java.util.*;
class code {
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number:");
		String ch = sc.next();
		char cha = ch.charAt(0);

		if(cha>=97 && cha<=122) {
			System.out.println(cha+" is lowercase");
		} else {
			System.out.println(cha+" is uppercase");
		}
		sc.close();
	}
}
