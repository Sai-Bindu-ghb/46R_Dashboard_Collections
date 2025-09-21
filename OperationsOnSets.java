package com.dashboard.collections;

import java.util.HashSet;

public class OperationsOnSets {

	public static void main(String[] args) {
		HashSet<Integer> hs1=new HashSet<>();
		HashSet<Integer> hs2=new HashSet<>();
		
		hs1.add(78);
		hs1.add(50);
		hs1.add(90);
		hs1.add(10);
		hs1.add(20);
		
		hs2.add(60);
		hs2.add(40);
		hs2.add(80);
		hs2.add(10);
		hs2.add(20);
		
		//union
		HashSet<Integer> union=new HashSet<>(hs1);
		union.addAll(hs2);
		System.out.println(union);
		
		
		//intersection
		HashSet<Integer> intersection=new HashSet<>(hs1);
		intersection.retainAll(hs2);
		System.out.println(intersection);
		
		//difference
		HashSet<Integer> difference=new HashSet<>(hs1);
		difference.removeAll(hs2);
		System.out.println(difference);
		
		

	}

}
