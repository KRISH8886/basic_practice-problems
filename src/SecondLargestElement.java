
public class SecondLargestElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] array= {22,4985,33,45,25,678,9876};
		SecondLargestElement obj =new SecondLargestElement();
		obj.secondarr(array);
	}
	
	void secondarr(int[] arr) {
		
		int secondarr=arr[0];
		int firstlarge=arr[0];
		for(int i=1;i<=arr.length-1;i++) {
			
			if(arr[i]>secondarr) {
				firstlarge=secondarr;
				secondarr= arr[i];
				System.out.println("loop1    "+secondarr);
				System.out.println("loop2    " +firstlarge);
			}
			//else if (arr[i] > firstlarge && arr[i] != secondarr) {
              //  firstlarge = arr[i];
            //}
		}
		System.out.println(secondarr);
		System.out.println(firstlarge);
	}

}
