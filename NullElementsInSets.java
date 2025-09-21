package com.dashboard.collections;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class NullElementsInSets {

	public static void main(String[] args) {
		
		HashSet<Integer> hs=new HashSet<>();
		hs.add(null);
		System.out.println(hs);
		
		LinkedHashSet<Integer> hs1=new LinkedHashSet<>();
		hs1.add(null);
		System.out.println(hs1);
		
		Set<Integer> hs2=new TreeSet<>();
		hs2.add(null);
		System.out.println(hs2);

	}

}
