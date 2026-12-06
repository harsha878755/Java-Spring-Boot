package com.tnsif.polymorphism;
class Calulator{
	int add(int a,int b) {
		return a+b;
	}
	int add(int a,int b,int c) {
		return a+b+c;
	}
	double add(double a,double b) {
		return a+b;
	}
}

public class Methodoverloadingdemo {
	public static void main(String [] args) {
		Calulator c=new Calulator();
		System.out.println("addition 1:"+c.add(1, 4));
		System.out.println("addition 2:"+c.add(1,3,6));
		System.out.println("addition 3:"+c.add(0, 0));
	}

}
