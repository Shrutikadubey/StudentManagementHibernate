package com.student.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.student.model.Student;

public class StudentDAO {
	private static final SessionFactory sessionFactory = new Configuration()
			.configure("hibernate.cfg.xml")
			.buildSessionFactory();
	
	public boolean saveStudent(Student student) {
		Transaction transaction = null;
		try(Session session = sessionFactory.openSession()){
			transaction = session.beginTransaction();
			session.save(student);
			transaction.commit();
			return  true;
			}
		catch (Exception e) {
			if (transaction!=null) {
				transaction.rollback();
			}
			e.printStackTrace();
			return false;
		}
	}
	public List<Student> getAllStudent(){
		try(Session session = sessionFactory.openSession()) {
			return session.createQuery("from Student",Student.class).list();
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
}
