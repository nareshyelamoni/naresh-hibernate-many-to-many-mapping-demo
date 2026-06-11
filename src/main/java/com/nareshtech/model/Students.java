package com.nareshtech.model;

import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table
public class Students {
	
	@Id
	private Integer id;
	@Column(name="Name")
	private String name;
	
	@ManyToMany(cascade = CascadeType.ALL)
	private Set<Courses> courses;
	
	@Override
	public String toString() {
		return "Students [id=" + id + ", name=" + name + ", courses=" + courses + "]";
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Set<Courses> getCourses() {
		return courses;
	}

	public void setCourses(Set<Courses> courses) {
		this.courses = courses;
	}

	public Students() {
		System.out.println("Student zero parameters constructor called....");
	}

}