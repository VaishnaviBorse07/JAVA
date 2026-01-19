package com.acc;

import java.util.*;
public class Demo1 {
       public static void main(String[] args) {
    	  List<String> list=new ArrayList<String>();
    	  list.add("John");
    	  list.add("Lisa");
    	  list.add("Madhu");
    	  list.add("Vaishu");
    	  list.add("Maithu");
    	  System.out.println(list.size());
    	  System.out.println(list);
    	  list.remove(2);
    	  System.out.println(list.size());
    	  System.out.println(list);
       }
}

