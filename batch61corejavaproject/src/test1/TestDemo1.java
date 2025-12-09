package test1;

//WAP to get name based on the Jersey number.
import java.util.Scanner;

//switch case 
public class TestDemo1 {

	void main() {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Jersey number : ");
		int jno = sc.nextInt();

		switch (jno) {
		case 7 -> System.out.println("MS Dhoni");
		case 18 -> System.out.println("Virat Kohli");
		case 45 -> System.out.println("Rohit Sharma");
		case 1 -> System.out.println("K L rahul");
		case 8 -> System.out.println("Jadeja");
		default -> System.out.println("unknown");

		}
	}
}
