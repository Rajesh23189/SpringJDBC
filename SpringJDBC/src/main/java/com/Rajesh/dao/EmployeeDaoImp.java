package com.Rajesh.dao;

import com.Rajesh.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@Repository("dao") //Give the default the of object
public class EmployeeDaoImp implements IEmployeeDao{

    @Autowired
    private DataSource dataSource;
    private String SQL_QUERY = "SELECT *FROM employee_details";

    List<Employee> employeeList = null;

    @Override
    public  List<Employee> getEmployeeInfo()
    {

        try
        {
            //St 1 : Register Driver
            //st 2: Connection

            //But Using HikariCP We solved step 1 and 2
            Connection connection = dataSource.getConnection();


            PreparedStatement preparedStatement = connection.prepareStatement(SQL_QUERY);
            ResultSet rs = preparedStatement.executeQuery();

            employeeList = new ArrayList<>();

            while (rs.next())
            {
               Employee employee = new Employee();


               employee.setId(rs.getInt(1));
               employee.setName(rs.getString(2));
               employee.setCity(rs.getString(3));

               employeeList.add(employee);
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
      return employeeList;
    }
}
