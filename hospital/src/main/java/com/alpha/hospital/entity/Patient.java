package com.alpha.hospital.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Patient {
	
	@Id
	private int id;
	private String name;
	private int bill;
	
	public Patient(int id, String name, int bill) {
		super();
		this.id = id;
		this.name = name;
		this.bill = bill;
	}

	public Patient() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getBill() {
		return bill;
	}

	public void setBill(int bill) {
		this.bill = bill;
	}

	@Override
	public String toString() {
		return "Patient [id=" + id + ", name=" + name + ", bill=" + bill + "]";
	}
	
	
	
	

}
