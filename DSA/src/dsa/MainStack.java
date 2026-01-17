package dsa;

public class MainStack {

	public static void main(String ar[]) {
    	  MyMainStack stack=new MyMainStack(5);
    	  stack.push(10);
    	  stack.push(20);
    	  stack.push(30);
    	  stack.display();
    	  System.out.println("Top Element:"+stack.peek());
    	  stack.pop();
    	  stack.display();
    	  System.out.println("size:"+stack.size());
      }
}
