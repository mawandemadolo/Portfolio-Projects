package com.teeth;

import java.util.Date;

public class Filling extends Procedure {
	
	public Filling() {
		super(390.99, new Date("01/10/2025"));
	}
	
	
	public void quote() {
		System.out.println("A Filling will be $" + this.cost);
	}
	
	public void schedule() {
		System.out.println("The next available date is " + this.next_available);
	}
	
	public void bill() {
		System.out.println("Your insurance has been charged and your deductible is $" + this.cost);
	}

}