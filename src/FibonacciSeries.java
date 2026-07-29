import java.util.Scanner;

public class FibonacciSeries {
	public static void main(String[] args) {
		Scanner Sc = new Scanner(System.in);
		
		int firstnum =0;
		int secondnum=1;
		int finalnum = Sc.nextInt();
		
		for(int i=0;i<=finalnum;i++) {
			int nextnum =firstnum+secondnum;
			firstnum=secondnum;
			secondnum=nextnum;
			
			if(firstnum>finalnum) {
				break;
				
			
			}
			System.out.println(firstnum);
		}
		
	}

}
