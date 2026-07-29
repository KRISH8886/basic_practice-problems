import java.util.Scanner;

public class powerOfNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner Sc=new Scanner(System.in);
		System.out.println("enter num ");
		 int num =Sc.nextInt();
		 System.out.println("power of value ");
		 int power=Sc.nextInt();
		 
		 powerOfnum1 totalvalue= new powerOfnum1();
		 totalvalue.powerOfNum(num, power);
	}
	

}
