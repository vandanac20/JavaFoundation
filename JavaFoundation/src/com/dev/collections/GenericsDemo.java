package com.dev.collections;

class GenericClass<T>{
	
	public void display(T a, T b) {
		System.out.println("The output is : "+ a+b);
	}

	
}
interface GenericInterface<T>{
	T concat(T a, T b);

	String concat(String a, String b);
}

class TesTgenericInterface implements GenericInterface<Integer>{

	@Override
	public Integer concat(Integer a, Integer b) {
		return a+b;
	}

	@Override
	public String concat(String a, String b) {
		// TODO Auto-generated method stub
		return null;
	}

	
}

class TesTgenericInterfacestr implements GenericInterface<Integer>{

	@Override
	public String concat(String a, String b) {
		return a+b;
	}

	@Override
	public Integer concat(Integer a, Integer b) {
		// TODO Auto-generated method stub
		return null;
	}

	

	
}

public class GenericsDemo {

	public static void main(String[] args) {
		GenericClass<Integer> obj= new GenericClass<>();
		obj.display(10,20);
		
		GenericClass<String> s= new GenericClass<>();
		s.display("Vandana", "C");
		
	

	}

}
