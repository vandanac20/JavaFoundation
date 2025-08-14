package com.dev.hash;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.TreeMap;

public class HashDemo {

	public static void main(String[] args) {
		// HashTable
		
		Hashtable<String,Integer> h=new Hashtable<>();
		h.put("Maths", 78);
		h.put("CS", 90);
		h.put("English", 89);
		h.put("Science", 98);
		System.out.println(h);
		
		for(Entry<String,Integer> h1 :h.entrySet()) {
			System.out.println(h1.getKey()+":"+h1.getValue());
			
		}
		System.out.println("******************");
		// HashMap

		HashMap<String,Integer> hm=new HashMap<>();
		hm.put("Maths", 78);
		hm.put("CS", 90);
		hm.put("English", 89);
		hm.put("Science", 98);
		System.out.println(hm);

		for(Entry<String,Integer> hm1 :hm.entrySet()) {
			System.out.println(hm1.getKey()+":"+hm1.getValue());

		}
		
		System.out.println("******************");
		// LinkedHashMap

		LinkedHashMap<String,Integer> lhm=new LinkedHashMap<>();
		lhm.put("Maths", 78);
		lhm.put("CS", 90);
		lhm.put("English", 89);
		lhm.put("Science", 98);
		System.out.println(lhm);

		for(Entry<String,Integer> lhm1 :lhm.entrySet()) {
			System.out.println(lhm1.getKey()+":"+lhm1.getValue());

		}
		System.out.println("******************");
		// TreeMap

		TreeMap<String,Integer> t=new TreeMap<>();
		t.put("Maths", 78);
		t.put("CS", 90);
		t.put("English", 89);
		t.put("Science", 98);
		System.out.println(t);

		for(Entry<String,Integer> t1 :t.entrySet()) {
			System.out.println(t1.getKey()+":"+t1.getValue());

		}
		


	}

}
