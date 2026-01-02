package com.index;

public class Staticassignment {
	static String name = "Priya";             //static variable
	static String course = "Full stack";      //static variable

	public static void main(String[] args) {
		//static variable accessed using class name
		System.out.println(Staticassignment.name + " is pursuing " + Staticassignment.course + " course.");
	}

}
