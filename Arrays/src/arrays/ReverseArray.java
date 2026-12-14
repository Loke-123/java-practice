package arrays;

public class ReverseArray {
	
	public static void main(String[] args) {
		int[] arr= {10,34,32,24,36,20,15};
		int[] newArr=ReverseArray.reverse(arr);
		int[] arr2= {19,36,33,32,24,15,14,43,5};
		ReverseArray.reverseUsingWhile(arr2);
        for(int a :newArr) {
        	System.out.println(a);
        }
	}
	static int[] reverse(int[] arr){
		int[] newArr = new int[arr.length];
		int j=0;
		for(int i=arr.length-1; i>=0;i--) {
			newArr[j]=arr[i];
			j++;
		}
		return newArr;
		
	}

static void reverseUsingWhile(int[] arr) {
	int start=0;
	int end=arr.length-1;
	while(start<end) {
		int temp=arr[start];
		arr[start]=arr[end];
		arr[end]= temp;
		start++;
		end--;
	}
	for(int a : arr) {
		System.out.println(a);
	}
}
}
