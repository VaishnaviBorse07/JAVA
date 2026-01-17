package dsa;

public class smallestsubarray { 
 public static int findMinSubArray(int[] arr,int s)
 {
	 int windowSum=0;
	 int minLength=Integer.MAX_VALUE;
	 int start=0;
	 for(int end=0;end<arr.length;end++)
	 {
		 windowSum+=arr[end];
		 while(windowSum>=s)
		 {
			 minLength=Math.min(minLength, end-start+1);
			 windowSum-=arr[start];
			 start++;
		 }
	 }
	 return minLength==Integer.MAX_VALUE ? 0:minLength;
 }
 public static void main(String[] args)
 {
	 int[] arr= {2,1,5,3,2};
	 int s=7;
	 System.out.println("smallest subarray length="+findMinSubArray(arr,s));
 }
}