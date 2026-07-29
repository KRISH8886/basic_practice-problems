
public class StrongNumber {
public static void main(String[] args) {
	StrongNumber obj =new StrongNumber();
	 obj.Strongnum(145);
	 
}

void Strongnum(int num) {
	int finalvalue=0;
	
	for(int i=num;i>0;i=i/10) {
		int value=i%10; 
		
		int valuefactor=1;
		for(int j=1;j<=value;j++) {
			valuefactor=valuefactor*j;
			
			
	}
		finalvalue= finalvalue+valuefactor;
	
}
	tofind( finalvalue , num);
}
void tofind(int finalvalue ,int num) {
	if(finalvalue==num) {
		System.out.println("yes it a strong num :  "+ num + " finala value  "+ finalvalue);
	}else {
		System.out.println("no it is not a strong num :  "+ num + " finala value  "+ finalvalue);
	}
}
}
