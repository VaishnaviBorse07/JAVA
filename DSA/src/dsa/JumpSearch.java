package dsa;

public class JumpSearch {
    public static int search(int[] arr, int key) {
    	int n =arr.length;
    	int step=(int)Math.sqrt(n);
    	int prev=0;
    	while(arr[Math.min(step, n)-1]<key) {
    		prev=step;
    		step+=(int)Math.sqrt(n);
    		if(prev>=n) {
    			return -1;
    		}
    	}
    	while(arr[prev]<key) {
    		prev++;
    		if(prev==Math.min(step, n))
    			return -1;
    	}
    		return arr[prev] == key ?prev:-1;
    	
    }
	public static void main(String[] args) {
		int[] arr= {10,20,30,40,50,60};
		System.out.println(search(arr,40));

	}

}