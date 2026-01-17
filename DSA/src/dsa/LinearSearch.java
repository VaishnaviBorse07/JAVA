package dsa;

class LinearSearch {
    public static int search(int[] arr,int key) {
    	for(int i=0;i<arr.length;i++) {
    		if(arr[i]==key) {
    			return i;
    			}		
    	}
    	return -1;
    }
    public static void main(String[] arg) {
    	int[] arr= {10,25,30,45,50};
    	int key=30;
    	int result=search(arr,key);
    	System.out.println(result!=-1?"Element found at index "+result:"Element not found");
    }
    	
}
