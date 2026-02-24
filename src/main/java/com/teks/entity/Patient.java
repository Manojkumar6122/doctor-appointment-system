package com.teks.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="patients")
public class Patient {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String phone;
    private Integer age;
    private String gender;
 
	private String address;
	
	   public Patient() {
			super();
		}

	   public Patient( String name, String email, String phone, Integer age, String gender, String address) {
		
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.age = age;
		this.gender = gender;
		this.address = address;
	   }

	   public Long getId() {
		   return id;
	   }

	   public void setId(Long id) {
		   this.id = id;
	   }

	   public String getName() {
		   return name;
	   }

	   public void setName(String name) {
		   this.name = name;
	   }

	   public String getEmail() {
		   return email;
	   }

	   public void setEmail(String email) {
		   this.email = email;
	   }

	   public String getPhone() {
		   return phone;
	   }

	   public void setPhone(String phone) {
		   this.phone = phone;
	   }

	   public Integer getAge() {
		   return age;
	   }

	   public void setAge(Integer age) {
		   this.age = age;
	   }

	   public String getGender() {
		   return gender;
	   }

	   public void setGender(String gender) {
		   this.gender = gender;
	   }

	   public String getAddress() {
		   return address;
	   }

	   public void setAddress(String address) {
		   this.address = address;
	   }

	   @Override
	   public String toString() {
		return "Patient [id=" + id + ", name=" + name + ", email=" + email + ", phone=" + phone + ", age=" + age
				+ ", gender=" + gender + ", address=" + address + "]";
	   }
	   
}
