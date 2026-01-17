package dsa;

class BinarySearch {
	public static int search(int[] arr,int key) {
		int low=0,high=arr.length-1;
		while(low<=high) {
			int mid=(low+high)/2;
			if(arr[mid]==key) {
				return mid;
			}
			else if(key<arr[mid]) {
				high=mid-1;
			}
			else {
				low=mid+1;
			}
		}
		return -1;
	}
	public static void main(String[] arg) {
    	int[] arr= {10,25,30,45,50};
    	int key=45;
    	int result=search(arr,key);
    	System.out.println(result!=-1?"Element found at index "+result:"Element not found");
    }
}
