package com.nopcommerce.demo.constants;

import com.google.gson.annotations.SerializedName;

public class UserData{

	@SerializedName("address")
	private String address;

	@SerializedName("name")
	private String name;

	@SerializedName("age")
	private String age;

	@SerializedName("email")
	private String email;

	public void setAddress(String address){
		this.address = address;
	}

	public String getAddress(){
		return address;
	}

	public void setName(String name){
		this.name = name;
	}

	public String getName(){
		return name;
	}

	public void setAge(String age){
		this.age = age;
	}

	public String getAge(){
		return age;
	}

	public void setEmail(String email){
		this.email = email;
	}

	public String getEmail(){
		return email;
	}
}