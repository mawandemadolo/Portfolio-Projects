package com.teeth;

import java.util.Date;

public class Cleaning extends Procedure {
	
	public Cleaning() {
		super(259.49, new Date("01/05/2025"));
	}
	
	public void quote() {
		System.out.println("A Cleaning will be $" + this.cost);
	}
	
	public void schedule() {
		System.out.println("The next available date is " + this.next_available);
	}
	
	public void bill() {
		System.out.println("Your insurance has been charged and your deductible is $" + this.cost);
	}

}