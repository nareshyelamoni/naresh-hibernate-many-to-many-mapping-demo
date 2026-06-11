package com.nareshtech.model;

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table
public class Courses {
	@Id
	private Integer courseId;
	@Column(name="Course")
	private String course;
	
	@ManyToMany(mappedBy = "courses")
	private Set<Students> students;
	
	public Integer getCourseId() {
		return courseId;
	}
	public void setCourseId(Integer courseId) {
		this.courseId = courseId;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	@Override
	public String toString() {
		return "Courses [courseId=" + courseId + ", course=" + course + "]";
	}
	
	
	
}
