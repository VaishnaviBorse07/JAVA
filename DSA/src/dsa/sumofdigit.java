package dsa;

class sumofdigit {
      static int sumofdigits(int n) {
    	  /* int sum=0;
    	 while(n!=0) {
    		  int last=n%10;//extract the last digit
    		  sum+=last;//add last digit to sum
    		  n/=10;//remove the last digit
    	  }
    	  return sum;*/
    	 /* if (n==0)
    		  return 0;
    	  return (n%10)+sumofdigits(n/10);//recursive*/
    	 String s=Integer.toString(n);
    	 int sum=0;
    	 for(char ch: s.toCharArray())
    	 {
    		 sum+=ch-'0';
    	 }
    	 return sum;
      }
      public static void main(String[] arg) {
    	  System.out.println(sumofdigits(123));
      }
}
