
public class powerOfnum1 {
	
 
	void powerOfNum(int num,int power) {
		int value=1;
		 for(int i=1;i<=power;i++) {
			 value =value*num;
			 
		 }
		 System.out.println("Given num  :"+ num +" powernum  "+ power +"totalValue  :" + value );
	}
}
