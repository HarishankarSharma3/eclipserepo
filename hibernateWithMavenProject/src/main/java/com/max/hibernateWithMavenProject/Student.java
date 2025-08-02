 package com.max.hibernateWithMavenProject;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "mystudents")
public class Student {

	@Id
	private int id;

	private String name;

	private String city;

	private String qulification;
	
	private Certificate certi;
	
	

	public Certificate getCerti() {
		return certi;
	}

	public void setCerti(Certificate certi) {
		this.certi = certi;
	}

	@Override
	public String toString() {

		return this.id + " : " + this.name + " : " + this.city + " : " + this.qulification;
	}

	public Student() {
		super();

	}

	public Student(int id, String name, String city, String qulification) {
		super();
		this.id = id;
		this.name = name;
		this.city = city;
		this.qulification = qulification;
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

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getQulification() {
		return qulification;
	}

	public void setQulification(String qulification) {
		this.qulification = qulification;
	}

}
