
public class AverageOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] array=  {10, 20, 30, 40} ;
		AverageOfArray obj = new AverageOfArray();
		obj.avearge(array);
	}
	void avearge(int[] arr) {
		int averagenum=0;
		//for(int i=0;i<arr.length;i++) {
		for (int i = 0; i < arr.length; i++) {
			averagenum +=arr[i];
		}
		float findaveg = averagenum/arr.length;
		System.out.println(findaveg);
		}

}
