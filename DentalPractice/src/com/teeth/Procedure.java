package com.teeth;

import java.util.Date;

public abstract class Procedure {
	public abstract void quote();
	public abstract void schedule();
	public abstract void bill();
	protected double cost; 
	protected Date next_available;
	
	public Procedure(double cost, Date date) {
		this.cost = cost;
		this.next_available = date;
	}
	
	public void orderSupplies() {
		System.out.println("Your Supplies order has been confirmed.");
	}
}