import java.util.Scanner;

public class SumOfNum {

	public static void main(String[] args) {
		Scanner Sc=new Scanner(System.in);
		// TODO Auto-generated method stub
		System.out.println("enter start num");
		int FirstNum= Sc.nextInt();
		System.out.println("enter End num");
		int LastNum= Sc.nextInt();
		int count=0;
		for(int i=FirstNum;i<=LastNum;i++) {
			count =count+i;
				
		}
		System.out.println("enter Sum of num  :"+ count );
	}

}
