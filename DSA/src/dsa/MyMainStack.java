package dsa;
class MyMainStack {
       private int[] stack;
       private int top;
       private int capacity;
       
       //constructor
       public MyMainStack(int capacity) {
    	   this.capacity=capacity;
    	   stack=new int[capacity];
    	   top=-1;
       }
       //push operation 
       public void push(int value) {
    	   if(isFull()) {
    		   throw new RuntimeException("Stack Overflow");
    	   }
    	   stack[++top]=value;
       }
       //pop operation
       public int pop() {
    	   if (isEmpty()) {
    		   throw new RuntimeException("Stack Underflow");
    	   }
    	   return stack[top];
       }
       //peek operation
       public int peek() {
    	   if(isEmpty()) {
    		   throw new RuntimeException("Stack is empty");
    	   }
    	   return  stack[top];
       }
       //isEmpty
       public boolean isEmpty() {
    	   return top==-1;
       }
       //isFull
       public boolean isFull() {
    	   return top == capacity-1;
       }
       //size
       public int size() {
    	   return top+1;
       }
       
       //display stack
       public void display() {
    	   System.out.print("stack (top->bottom):");
    	   for(int i=top;i>=0;i--) {
    		   System.out.print(stack[i]+" ");
    		   }
    	   System.out.println();
    	   }
 }

