package com.dashboard.collections;

import java.util.*;

public class RemovingDuplicatesFromList {

	public static void main(String[] args) {
		
		ArrayList<Integer> al=new ArrayList<>();
		al.add(78);
		al.add(45);
		al.add(50);
		al.add(56);
		al.add(45);
		System.out.println(al);
		Set<Integer> s=new HashSet<>(al);
		System.out.println(s);
	}

}
