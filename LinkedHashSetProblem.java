package com.dashboard.collections;

import java.util.LinkedHashSet;

public class LinkedHashSetProblem {

	public static void main(String[] args) {
		LinkedHashSet<Integer> ls=new LinkedHashSet<>();
        ls.add(10);
        ls.add(20);
        ls.add(30);
        ls.add(10);
        System.out.println(ls);
        ls.remove(30);
        System.out.println(ls);

	}

}
