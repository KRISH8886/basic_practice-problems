import java.util.Scanner;

public class LargestAndSmallest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner Sc=new Scanner(System.in);
		
		int[] array = {2,3,-4,5,93334,22,-99};
		
		
		LargestAndSmallest obj=new LargestAndSmallest();
		obj.findLarge(array);
	}
	
	void findLarge(int arr[]) {
		int largestarr= arr[0];
		int smallestarr= arr[0];
		for(int i=1;i<=arr.length-1;i++) {
			System.out.println(arr[i]);
			
			if(arr[i]>largestarr) {
				largestarr=arr[i];
			}if(arr[i]<smallestarr) {
				smallestarr=arr[i];
				
			}
			
			
			
		}
		System.out.println("largest   :"+largestarr);
		System.out.println("smallest   :"+smallestarr);
	}

}
