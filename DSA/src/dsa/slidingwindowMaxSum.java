package dsa;

public class slidingwindowMaxSum {
      public static int maxSum(int[] arr,int k) {
    	  int windowSum=0;
    	  int maxSum=0;
    	  //First window
    	  for(int i=0;i<k;i++) {
    		  windowSum+=arr[i];
    	  }
    	  maxSum=windowSum;
    	  //slide the window
    	  for(int i=k;i<arr.length;i++) {
    		  windowSum+=arr[i];//add next element
    		  windowSum-=arr[i-k];//remove previous element
    		  maxSum=Math.max(maxSum, windowSum);
    	  }
    	  return maxSum;
      }
      public static void main(String[] args) {
    	  int[] arr= {2,1,5,1,3,2};
    	  int k=2;
    	  System.out.println("Maximun sum = "+maxSum(arr,k));
    	  int max=0;
    	  
      }
}
