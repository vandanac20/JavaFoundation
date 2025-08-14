package com.dev.hash;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class BankHash {


	public static void main(String[] args) {
		HashMap<Customer, Account> customerAccDetails=new HashMap<>();
		
		customerAccDetails.put(new Customer(111,"Vandana"), new Account(123456,10000.0));
		customerAccDetails.put(new Customer(112,"Eswar"), new Account(456789,20000.0));
		
		Set<Entry<Customer,Account>> custDetails = customerAccDetails.entrySet();
		
		for(Entry<Customer,Account>item:custDetails) {
			Customer c= item.getKey();
			Account a= item.getValue();
			System.out.println(c.getCustName()+"-"+a.getBalance());
			}

	}

}
