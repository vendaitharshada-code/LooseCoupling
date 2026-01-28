package com.entity;

public class Company {
	int cId;
	String cname;
	Employee emp;

	public Company() {

	}

	public Company(int cId, String cname, Employee emp) {
		super();
		this.cId = cId;
		this.cname = cname;
		this.emp = emp;
	}

	public int getcId() {
		return cId;
	}

	public void setcId(int cId) {
		this.cId = cId;
	}

	public String getCname() {
		return cname;
	}

	public void setCname(String cname) {
		this.cname = cname;
	}

	public Employee getEmp() {
		return emp;
	}

	public void setEmp(Employee emp) {
		this.emp = emp;
	}

	@Override
	public String toString() {
		return "Company [cId=" + cId + ", cname=" + cname + ", emp=" + emp + "]";
	}

}
