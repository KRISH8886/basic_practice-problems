import java.util.Scanner;

public class Findfactors {
	public static void main(String[] args) {
		Scanner Sc = new Scanner(System.in);
		System.out.println("enter number ");
		int num= Sc.nextInt();
		
		for(int i=1;i<=num;i++) {
			if(num%i==0) {
				System.out.println(i);
			}
		}
		
	}
}
