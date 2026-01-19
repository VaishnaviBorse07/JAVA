package com.acc;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.ArrayList;
import java.util.Iterator;

public class Demo2 {
    public static void main(String[] args) {

        List<Integer> nums = new ArrayList<Integer>();
        nums.add(2);
        nums.add(4);
        nums.add(3);
        nums.add(1);
        nums.add(5);
        nums.add(5);
        nums.add(9);
        nums.add(6);
        nums.add(0);
        nums.add(6);

        Set<Integer> sortedNum = new TreeSet<Integer>(nums);

        Iterator<Integer> itr = sortedNum.iterator();
        while (itr.hasNext()) {
            Integer emp = itr.next();
            System.out.print(emp + " ");
        }
    }
}
