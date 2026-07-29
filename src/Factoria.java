import java.util.Scanner;

public class Factoria {
	public static void main(String[] args) {
		Scanner Sc= new Scanner(System.in);
		
		int num = Sc.nextInt();
		int factornum=1;
		for(int i=1;i<=num;i++) {
			factornum=i*factornum;
			
			
		}
		System.out.println(factornum);
		
		
	}
}
