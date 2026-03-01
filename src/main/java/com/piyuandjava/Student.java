package com.piyuandjava;

public class Student {
	// How to Initialize Value in Spring
	private int id;
	private String name;
	private String address;
	private String[] subject; // string type cha array[] ahe jat subjet stored hote

	void display() {
		System.out.println("ID          :" + id);
		System.out.println("NAME        :" + name);
		System.out.println("ADDRESS     :" + address);
		
		for (String s : subject) {
			System.out.println(s);
		}

		System.out.println("--------------------------------");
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

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String[] getSubject() {
		return subject;
	}

	public void setSubject(String[] subject) {
		this.subject = subject;
	}

}
