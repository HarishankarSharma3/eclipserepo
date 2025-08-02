package com.springCore;

public class Student {
	private int studentId;
	private String studentName;
	private String studentCity;
	private String studentNumber;
	private String studentQulification;
	
	 

	  @Override
	public String toString() {
		return "Student [studentId=" + studentId + ", studentName=" + studentName + ", studentCity=" + studentCity
				+ ", studentNumber=" + studentNumber + ", studentQulification=" + studentQulification + "]";
	}

	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Student(int studentId, String studentName, String studentCity, String studentNumber,
			String studentQulification) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
		this.studentCity = studentCity;
		this.studentNumber = studentNumber;
		this.studentQulification = studentQulification;
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public String getStudentCity() {
		return studentCity;
	}

	public void setStudentCity(String studentCity) {
		this.studentCity = studentCity;
	}

	public String getStudentNumber() {
		return studentNumber;
	}

	public void setStudentNumber(String studentNumber) {
		this.studentNumber = studentNumber;
	}

	public String getStudentQulification() {
		return studentQulification;
	}

	public void setStudentQulification(String studentQulification) {
		this.studentQulification = studentQulification;
	}

}
