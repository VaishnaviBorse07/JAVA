package dsa;

public class findAverage {
      public static void findAverage(int[] arr,int k) {
    	  double windowSum=0;
    	  for(int i=0;i<k;i++) {
    		  windowSum+=arr[i];
    	  }
    	  System.out.println(windowSum/k);
    	  for(int i=k;i<arr.length;i++) {
    		  windowSum+=arr[i];//add next element
    		  windowSum-=arr[i-k];//remove previous element
    		  System.out.println(windowSum/k);
    	  }
      }
      public static void main(String[] args) {
    	  int[] arr= {1,3,2,6,-1,4,1,8,2};
    	  int k=5;
    	  findAverage(arr,k);
      }
}
