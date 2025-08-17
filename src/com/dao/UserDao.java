package com.dao;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projection;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.configuration.HibernateConfig;
import com.entity.Employee;

public class UserDao {
 
	//To save the records
	public boolean saveEmployee(Employee employee) {
		SessionFactory factory = HibernateConfig.getSessionFactory();
		Session session = factory.openSession();
		session.save(employee);
		session.beginTransaction().commit();
		return true;
	}

	// get the name of the Employee

	public List<String> getAllEmployee() {
		SessionFactory factory = HibernateConfig.getSessionFactory();
		Session session = factory.openSession();
		Criteria c = session.createCriteria(Employee.class);
		c.setProjection(Projections.property("Name"));
		List<String> nameList = c.list();
		return nameList;
	}

	//Count Of Employee
	public long getCountOfEmp() {
		SessionFactory factory = HibernateConfig.getSessionFactory();
		Session session = factory.openSession();
		Criteria criteria = session.createCriteria(Employee.class);
		criteria.setProjection(Projections.count("Name"));
		long count = (long) criteria.uniqueResult();
		return count;
	}

	//department list
	public List<String> getDepartments() {
		SessionFactory factory = HibernateConfig.getSessionFactory();
		Session session = factory.openSession();
		Criteria criteria = session.createCriteria(Employee.class);
		criteria.setProjection(Projections.property("Department"));
		List<String> dep = criteria.list();		
		return dep;
	}
    
	//How many employees work in each department
	public List<Object[]> getCountOfDepartment() {
		SessionFactory factory = HibernateConfig.getSessionFactory();
		Session session = factory.openSession();
		String sql = "SELECT department, COUNT(*) FROM employee GROUP BY department";
        List<Object[]> resultList = session.createNativeQuery(sql).getResultList();

        session.close();
        return resultList;
	}

	//. Who is the highest-paid employee? 
	  public void getHighestPaidEmployee() {
		SessionFactory factory = HibernateConfig.getSessionFactory();
		Session session = factory.openSession();
		Criteria criteria = session.createCriteria(Employee.class);
		criteria.setProjection(Projections.max("Salary"));
		double maxSalary = (double) criteria.uniqueResult();
		
		Criteria criteria2 = session.createCriteria(Employee.class);
		criteria2.add(Restrictions.eq("Salary", maxSalary));

	    List<Employee> list = criteria2.list();
		
		for (Employee employee : list) {
			System.out.println(employee);
		}
		
	 }

	//. Who is the lowest-paid employee? 
	public void getLowestPaidEmployee() {
		SessionFactory factory = HibernateConfig.getSessionFactory();
		Session session = factory.openSession();
		
		Criteria criteria = session.createCriteria(Employee.class);
		criteria.setProjection(Projections.min("Salary"));
		double minSalary = (double) criteria.uniqueResult();
		
		Criteria criteria2 = session.createCriteria(Employee.class);
		criteria2.add(Restrictions.eq("Salary", minSalary));
		
		List<Employee> list = criteria2.list();
		
		for (Employee employee : list) {
			System.out.println(employee);
		}
	}

	// How many employees earn more than RS 20000 per year? 
	public void getCount() {
		SessionFactory factory = HibernateConfig.getSessionFactory();
		Session session = factory.openSession();
		
		Criteria criteria = session.createCriteria(Employee.class);
		criteria.add(Restrictions.gt("Salary",20000d));
		criteria.setProjection(Projections.count("ID"));
		
		Long count = (Long) criteria.uniqueResult(); // use Long, not int
		System.out.println("Number of employees earning more than Rs. 20000: " + count);

		session.close();
  	}

	//What is the average salary of all employees? 
	public void getAvgSalary() {
		SessionFactory factory = HibernateConfig.getSessionFactory();
		Session session = factory.openSession();
		
		Criteria criteria = session.createCriteria(Employee.class);
		criteria.setProjection(Projections.avg("Salary"));
		double avgSalary = (double) criteria.uniqueResult();
		
		System.out.println("Average salary of Employee is : "+avgSalary);
		
		
		
	}

	//Who are the top 5 highest-paid employees? 
	public void getTopEmployees() {
		SessionFactory factory = HibernateConfig.getSessionFactory();
		Session session = factory.openSession();
		
		Criteria criteria = session.createCriteria(Employee.class);
		criteria.addOrder(Order.desc("Salary"));
		criteria.setMaxResults(5);
		List<Employee> list = criteria.list();
		
		for (Employee employee : list) {
			System.out.println(employee);
	    }
		
	}

	//Who are the employees in the Marketing department? 
	public void getEmployeeInMarketing() {
	    SessionFactory factory = HibernateConfig.getSessionFactory();
	    Session session = factory.openSession();

	    Criteria criteria = session.createCriteria(Employee.class);
	    criteria.add(Restrictions.eq("Department", "Marketing")); // use correct field name

	    List<Employee> list = criteria.list();
	    if(list.isEmpty()) {
	    	System.out.println("There no No Department Like Marketing");
	    }
	    else {
	    for (Employee employee : list) {
	        System.out.println("Employess with Marketing Department : "+employee);
	    }

	    session.close();
	}
	
	}

	//How many employees have a salary between RS 15000 and RS 25000? 
	public void getSalaryBetween() {
		SessionFactory factory = HibernateConfig.getSessionFactory();
	    Session session = factory.openSession();
	    Criteria criteria = session.createCriteria(Employee.class);
	    criteria.add(Restrictions.between("Salary", 15000d,25000d));
	    criteria.setProjection(Projections.rowCount()); // This tells Hibernate to count rows

	    Long count = (Long) criteria.uniqueResult();

	    System.out.println("Count of Employees with Salary Between 15000 to 25000 is = " + count);

	    session.close();	}

	public void CheckNullSalary() {
	SessionFactory factory = HibernateConfig.getSessionFactory();
    Session session = factory.openSession();
    Criteria criteria = session.createCriteria(Employee.class);
    criteria.add(Restrictions.isNull("Salary"));
    
    List<Employee> list = criteria.list();
    if (list.isEmpty()) {
        System.out.println("No employees found with NULL salary.");
    } else {
        for (Employee employee : list) {
            System.out.println(employee);
        }
    }

    session.close();
	
	}

	//Who are the employees with a first name starting with "J"? 
	public void CheckLikeMethods() {
		SessionFactory factory = HibernateConfig.getSessionFactory();
	    Session session = factory.openSession();
	    Criteria criteria = session.createCriteria(Employee.class);
	    criteria.add(Restrictions.like("Name", "J%").ignoreCase());
	    List<Employee> list = criteria.list();
	    if(list.isEmpty()) {
	    	System.out.println("No Record Name Start with J");
	    }
	    else {
	    	for (Employee employee : list) {
	    		System.out.println("Employee who's Name Start with J");
				System.out.println(employee);
			}
	    }
	  
	}
	
	// What is the total salary expenditure of the company? 
	public void CheckSalaryExpenditure() {
		SessionFactory factory = HibernateConfig.getSessionFactory();
	    Session session = factory.openSession();
	    Criteria criteria = session.createCriteria(Employee.class);
	    criteria.setProjection(Projections.sum("Salary"));
	    double totalSalary = (double) criteria.uniqueResult();	
	    System.out.println("Total Expenditure of the company is : "+totalSalary);
	    
	}
	
	//How many employees are there in Pune location?
	public void getCountLocation() {
		SessionFactory factory = HibernateConfig.getSessionFactory();
	    Session session = factory.openSession();
	    Criteria criteria = session.createCriteria(Employee.class);
	    criteria.add(Restrictions.eq("Location","Pune"));
	    criteria.setProjection(Projections.rowCount());
	    Number count = (Number) criteria.uniqueResult();
	    
	    System.out.println("Employes with  the pune location are "+count);
		
	}

	//. What is the average salary of employees in Dev department? 
	public void getAvgOfDevelopment() {
		SessionFactory factory = HibernateConfig.getSessionFactory();
	    Session session = factory.openSession();
	    Criteria criteria = session.createCriteria(Employee.class);
	    criteria.add(Restrictions.eq("Department", "Dev"));
	    criteria.setProjection(Projections.avg("Salary"));
	    double avgsalary = (double) criteria.uniqueResult();
	    System.out.println("Average salary of the development department :"+avgsalary);
		
	}
	
	// Who are the employees with salaries above the average? 

	public void checkEmployees() {
		SessionFactory factory = HibernateConfig.getSessionFactory();
	    Session session = factory.openSession();
	    Criteria criteria = session.createCriteria(Employee.class);
	    criteria.setProjection(Projections.avg("Salary"));
	    double avgsalary = (double) criteria.uniqueResult();
	    
	    Criteria criteria2 = session.createCriteria(Employee.class);
	    criteria2.add(Restrictions.gt("Salary",avgsalary));
	    
	    List<Employee> list = criteria2.list();
	    for (Employee employee : list) {
			System.out.println(employee);
		}
	  
		
	}

	//Who are the employees with the lowest salary in Test department? 
	public void getLowestSalary() {
		SessionFactory factory = HibernateConfig.getSessionFactory();
	    Session session = factory.openSession();
	    Criteria criteria = session.createCriteria(Employee.class);
	    criteria.add(Restrictions.eq("Department","Test"));
	    criteria.addOrder(Order.asc("Salary"));
	    
	    List<Employee> list = criteria.list();
	    Employee emp = list.get(0);
	    System.out.println("The employees with the lowest salary in Test department");
	    System.out.println(emp);
		
	}
	
	//What is the total salary expenditure in Dev and Support department?
	public void getExpenditure() {
		SessionFactory factory = HibernateConfig.getSessionFactory();
	    Session session = factory.openSession();
	    Criteria criteria = session.createCriteria(Employee.class);
	    
	    criteria.add(Restrictions.in("Department", new String[]{"Dev", "support"}));
	    criteria.setProjection(Projections.sum("Salary"));
	    double expenditure = (double) criteria.uniqueResult();
	    System.out.println("The total salary expenditure in Dev and Support department : "+expenditure);
	    
		
		
	}
	//What is the total salary expenditure in Pune location? 

	public void getSalary() {
		SessionFactory factory = HibernateConfig.getSessionFactory();
	    Session session = factory.openSession();
	    Criteria criteria = session.createCriteria(Employee.class);
	    criteria.add(Restrictions.eq("Location","Pune"));
	    criteria.setProjection(Projections.sum("Salary"));
	    double totalSalary  = (double) criteria.uniqueResult();
	    System.out.println("Total salary expenditure in Pune location:"+totalSalary);
	    
	}
	
	//. Who are the employees with a salary greater than the average salary of 
	//Dev department? 

	public void getEmployees() {
		SessionFactory factory = HibernateConfig.getSessionFactory();
	    Session session = factory.openSession();

	    // Step 1: Get average salary of Dev department
	    Criteria avgCriteria = session.createCriteria(Employee.class);
	    avgCriteria.add(Restrictions.eq("Department", "Dev"));
	    avgCriteria.setProjection(Projections.avg("Salary"));
	    
	    Double devAvgSalary = (Double) avgCriteria.uniqueResult();

	    if (devAvgSalary == null) {
	        System.out.println("No employees found in Dev department.");
	        return;
	    }

	    // Step 2: Get employees with salary greater than that average
	    Criteria empCriteria = session.createCriteria(Employee.class);
	    empCriteria.add(Restrictions.gt("Salary", devAvgSalary));

	    List<Employee> list = empCriteria.list();

	    if (list.isEmpty()) {
	        System.out.println("No employees with salary greater than Dev department average (" + devAvgSalary + ")");
	    } else {
	        System.out.println("Employees with salary greater than Dev department average (" + devAvgSalary + "):");
	        for (Employee emp : list) {
	            System.out.println(emp);
	        }
	    }

	    session.close();
	}
		
	}
