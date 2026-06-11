package com.nareshtech.app;

import java.util.HashSet;
import java.util.Set;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.exception.ConstraintViolationException;

import com.nareshtech.model.Courses;
import com.nareshtech.model.Students;

import jakarta.persistence.EntityExistsException;

public class LaunchManyToManyDemo {
	public static void main(String[] args) {
	SessionFactory sessionFactory=null;
	Session session=null;
	Transaction transaction=null;
	boolean flag=false;
	try{
		sessionFactory=new Configuration().addAnnotatedClass(Students.class).addAnnotatedClass(Courses.class).buildSessionFactory();
		session=sessionFactory.openSession();
		transaction=session.beginTransaction();
		
		Students st=new Students();
		st.setId(1);
		st.setName("Sathya");
		
		Students st1=new Students();
		st1.setId(2);
		st1.setName("Ram");
		
		Students st3=new Students();
		st3.setId(3);
		st3.setName("krish");
		
		Courses stCourse=new Courses();
		stCourse.setCourseId(1);
		stCourse.setCourse("JAVA");
		
		Courses stCourse2=new Courses();
		stCourse2.setCourseId(2);
		stCourse2.setCourse("PYTHON");
		
		Courses stCourse3=new Courses();
		stCourse3.setCourseId(3);
		stCourse3.setCourse(".NET");
		
		Set<Courses> courseList=new HashSet<Courses>();
		courseList.add(stCourse);
		courseList.add(stCourse2);
		courseList.add(stCourse3);
		
		Set<Courses> courseList1=new HashSet<Courses>();
		courseList1.add(stCourse);
		courseList1.add(stCourse2);
		
		st.setCourses(courseList);
		
		st1.setCourses(courseList1);
		
		st3.setCourses(courseList);
		session.persist(st);
		session.persist(st1);
		session.persist(st3);
		transaction.commit();
		System.out.println("Transaction commited succesfully...........");
		flag=true;
	}catch (EntityExistsException e) {
		System.out.println("Entity already exists: "+e.getMessage());
	}catch (ConstraintViolationException e) {
		System.out.println("Constraint violation: "+e.getMessage());
	}catch (HibernateException e) {
		System.out.println("Hibernate Exception: "+e.getMessage());
	}catch (Exception e) {
		System.out.println("Unexpected exception: "+e.getMessage());
	}finally {
		if(!flag) {
			if(transaction!=null) {
				transaction.rollback();
				System.out.println("Transaction rolled back successfully");
			}
		}
		if(session!=null) {
			session.close();
		}
		if(sessionFactory!=null) {
			sessionFactory.close();
		}
	}


}
}
