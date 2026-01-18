package com.teeth;

public class Main {

	public static void main(String[] args) {

			Procedure c = new Cleaning();
			Procedure f = new Filling();
			Procedure rc = new RootCanal();
			
			c.quote();
			c.schedule();
			c.orderSupplies();
			c.bill();
			
			f.quote();
			f.schedule();
			f.orderSupplies();
			f.bill();
			
			rc.quote();
			rc.schedule();
			rc.orderSupplies();
			((RootCanal) rc).schedulePeriodontist();
			rc.bill();
			
	}

}