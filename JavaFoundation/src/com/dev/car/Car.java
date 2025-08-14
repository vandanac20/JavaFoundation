package com.dev.car;

public class Car {
	    // 🔒 Private properties
	    private String company;
	    private String model;
	    private String engineVersion;
	    private String carType;

	    // 🚗 Constructor 1: Only company
	    public Car(String company) {
	        this.company = company;
	    }

	    // 🚙 Constructor 2: Company and carType
	    public Car(String company, String carType) {
	        this(company);
	        this.carType = carType;
	    }

	    // 🛻 Constructor 3: EngineVersion and carType
	    public Car(String engineVersion, String carType, String model) {
	    	this(carType);
	    	this.engineVersion = engineVersion;
	    	this.model=model;
	    }

	    @Override
	    public String toString() {
	        return 
	                "Company=" + company +", Model=" + model + ", Engine Version=" + engineVersion  +
	                ", Car Type= " + carType ;
	    }

	


	public static void main(String[] args) {
		Car car1 = new Car("Toyota");
        Car car2 = new Car("Hyundai", "SUV");
        Car car3 = new Car("V8 Turbo", "Sedan", "Fseries");

        System.out.println(car1);
        System.out.println(car2);
        System.out.println(car3);

	}

}
