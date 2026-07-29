import java.util.Scanner;

public class AromstrongNumber {
	public static void main(String[] args) {
		Scanner Sc=new Scanner(System.in);
		// TODO Auto-generated method stub
		System.out.println("enter start num");
		int FirstNum= Sc.nextInt();
		System.out.println("enter End num");
		int LastNum= Sc.nextInt();
		for(int i=FirstNum;i<=LastNum;i++) {
			int Num=i;
		int sum=0;
	for(int j=Num;j>0;j=j/10) {
		int digit=i%10;
		sum= sum+(i*i*i);
			
		}
	System.out.println("enter End num : "+ sum);
	}
		
	
	}


}
