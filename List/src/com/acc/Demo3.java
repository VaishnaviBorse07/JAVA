package com.acc;
import java.util.HashMap;
import java.util.Map;

public class Demo3{
	
	public static void main(String[] args)
	{
		HashMap<String,Integer> map = new HashMap<>();
		map.put("Maithili", 150);
		map.put("Vaishnavi", 180);
		map.put("Pranjali", 170);
		map.put("Shruti", 190);
		map.put("Saee", 170);
		for(Map.Entry<String,Integer>entry:map.entrySet()) {
			System.out.println(entry.getKey()+"==>"+entry.getValue());
		}		
	}

}