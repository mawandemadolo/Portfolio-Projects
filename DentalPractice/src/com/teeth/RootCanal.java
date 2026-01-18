package com.teeth;

import java.util.Date;

public class RootCanal extends Procedure {
	
	public RootCanal() {
		super(450.99, new Date("01/20/2025"));
	}

	public void quote() {
		System.out.println("A Root Canal will be $" + this.cost);
	}
	
	public void schedule() {
		System.out.println("The next available date is " + this.next_available);
	}
	
	public void schedulePeriodontist() {
		System.out.println("The Periodonist is scheduled.");
	}
	
	public void bill() {
		System.out.println("Your insurance has been charged and your deductible is $" + this.cost);
	}

}