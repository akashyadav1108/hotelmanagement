package com.Hotel.apis.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Customre {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int number;
	
	@Column(name="Customre_name")
	private String Cus_name;
	
	@Column(name="checkin day")
	private String in;
	
	public Customre(String cus_name, String in, String out) {
		super();
		Cus_name = cus_name;
		this.in = in;
		this.out = out;
	}

	@Column(name="checkout day")
	private String out;
	
	public Customre() {
		
	}
	
	@Override
	public String toString() {
		return "Customre [number=" + number + ", Cus_name=" + Cus_name + ", in=" + in + ", out=" + out + "]";
	}

	public int getNumber() {
		return number;
	}

	public void setNumber(int number) {
		this.number = number;
	}

	public String getCus_name() {
		return Cus_name;
	}

	public void setCus_name(String cus_name) {
		Cus_name = cus_name;
	}

	public String getIn() {
		return in;
	}

	public void setIn(String in) {
		this.in = in;
	}

	public String getOut() {
		return out;
	}

	public void setOut(String out) {
		this.out = out;
	}

	
}
