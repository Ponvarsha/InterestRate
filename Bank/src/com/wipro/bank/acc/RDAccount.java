package com.wipro.bank.acc;

public class RDAccount extends Account {

	public RDAccount(int tenure,float principal) {

		this.tenure=tenure;
		this.principal=principal;

	}

	

	public float calculateAmountDepoisted() {

		return principal*tenure*12;

	}

	

	public float calculateInterst() {

		int months=tenure*12;
		float r=rateOfInterst/100;
		float interest=(principal * months *(months + 1)/2)*(r/12);
		return interest;

		}

	
	}
