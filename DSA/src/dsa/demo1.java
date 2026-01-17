package dsa;

import java.util.Vector;

public class demo1 {
     public static void main(String[] args) {
    	 Vector<String> students=new Vector<>();
    	 students.add("Rahul");
    	 students.add("Anita");
    	 students.add("Sachin");
    	 System.out.println("Students: "+students);
    	 students.remove("Anita");
    	 System.out.println("after removal students: "+students);
    	 System.out.println("Element at inex 1: "+students.get(1));
    	 
    	 }
}
