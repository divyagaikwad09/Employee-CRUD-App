package com.tka.repositories;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tka.entity.Employee;

@Repository
public class EmployeeRepository {
	@Autowired
	private SessionFactory sessionFactory;

	public long addEmployee(Employee employee) {
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();

		Long id = (Long) session.save(employee);

		transaction.commit();
		session.close();
		return id;
	}

	public Employee getEmployeeByID(Long id) {
		Session session = sessionFactory.openSession();
		Employee employee = session.get(Employee.class, id);
		session.close();
		return employee;
	}

	public List<Employee> getEmployeeAll() {
		Session session = sessionFactory.openSession();
		List<Employee> list = session.createQuery("From Employee ", Employee.class).list();
		session.close();
		return list;
	}

	public void update(Employee oldEmployee) {
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();

		session.update(oldEmployee);

		transaction.commit();
		session.close();

	}

	public void deleteEmployee(Long id) {
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		Employee employee = session.get(Employee.class, id);
		if (employee != null) {
			session.delete(employee);
		}
		transaction.commit();
		session.close();

	}

}
