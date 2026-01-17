package dsa;

import java.util.Stack;

public class stack {
     public static void main(String[] arg) {
    	 Stack<Integer> stack=new Stack<>();
    	 stack.push(10);
    	 stack.push(20);
    	 stack.push(30);
    	 System.out.println("Stack: "+stack);
    	 System.out.println("Top element:"+stack.peek());
    	 stack.pop();
    	 System.out.print("after pop:"+stack);
     }
}
