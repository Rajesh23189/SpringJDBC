package com.Rajesh;

import com.Rajesh.dao.EmployeeDaoImp;
import com.Rajesh.dao.IEmployeeDao;
import com.Rajesh.model.Employee;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.List;

@SpringBootApplication
public class SpringJdbcApplication {

	public static void main(String[] args) {

		ConfigurableApplicationContext container = SpringApplication.run(SpringJdbcApplication.class, args);
		EmployeeDaoImp dao =container.getBean(EmployeeDaoImp.class);


		/*
		List<Employee> list = dao.getEmployeeInfo();
//		for(Employee e:list)
//		{
//			System.out.println(e);
//		}
		//Both Are same
		list.forEach(emp-> System.out.println(emp)); */


		//More Optimized
		dao.getEmployeeInfo().forEach(emp-> System.out.println(emp));
	}

}
