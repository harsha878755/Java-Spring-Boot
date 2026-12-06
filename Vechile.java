package com.tnsif.inheritanceprogram;
import java.util.Scanner;
//demo for inheritance
//parent class
class Vehicle{
	String brand;
	double rentperday;		
	public Vehicle(String brand, double rentperday) {
		super();
		this.brand = brand;
		this.rentperday = rentperday;
	}
	void displayDetails() {
		System.out.println("brand :"+brand);
		System.out.println("rent perday "+rentperday);
	}
}
//child class
class Car extends Vehicle{	
	int seatingCapcity;
	public Car(String brand, double rentperday, int seatingCapcity) {
		super(brand, rentperday);
		this.seatingCapcity = seatingCapcity;
	}
	void calculaterent(int days) {
		double total=rentperday*days;
		
		System.out.println("rental details :");
		System.out.println("seating capcity :"+seatingCapcity);
		System.out.println("rental days :"+days);
		System.out.println("Total rent"+total);
	}
}

public class Vehicledemo {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter vehicle brand");
	String brand=sc.nextLine();
	
	System.out.println("enter rent per day");
	double rent=sc.nextDouble();
	
	System.out.println("enter seating capcity");
	int seats=sc.nextInt();
	
	System.out.println("enter rental days");
	int days=sc.nextInt();
	
	Car c=new Car(brand,rent,seats);
	c.calculaterent(days);
}
}
