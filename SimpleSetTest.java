package com.dashboard.collections;
import java.util.HashSet;
import java.util.TreeSet;

public class SimpleSetTest {

	public static void main(String[] args) {
		int n = 100000; 

		
        HashSet<Integer> hashSet = new HashSet<>();
        TreeSet<Integer> treeSet = new TreeSet<>();
        long start, end;
        
       // HashSet test
        start = System.currentTimeMillis();
        for (int i = 0; i < n; i++) {
            hashSet.add(i);
        }
        end = System.currentTimeMillis();
        System.out.println("HashSet time: " + (end - start) + " ms");
        
       // TreeSet test
        start = System.currentTimeMillis();
        for (int i = 0; i < n; i++) {
            treeSet.add(i);
        }
        end = System.currentTimeMillis();
        System.out.println("TreeSet time: " + (end - start) + " ms");
	}

}
