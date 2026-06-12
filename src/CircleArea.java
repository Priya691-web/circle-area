import java.util.Scanner;

public class CircleArea {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int r = scan.nextInt();
		
		double area = 3.142 * r * r;
		
		System.out.printf("%.4f",area);
		

	}

}

