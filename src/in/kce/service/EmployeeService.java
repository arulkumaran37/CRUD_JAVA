package in.kce.service;

import in.kce.bean.Employee;
import in.kce.dao.EmployeeDAO;

public class EmployeeService {
	EmployeeDAO empdao;	
	public boolean saveEmployee(int empId,String empName,String desig) {
		Employee emp=new Employee();
		emp.setEmpId(empId);
		emp.setEmpName(empName);
		emp.setDesignation(desig);
		boolean result=new EmployeeDAO().saveEmployee(emp);
		return result;
	}

	public boolean updateEmployee(int empId,String empName,String desig) {

	    Employee emp = new Employee();
	    emp.setEmpId(empId);
	    emp.setEmpName(empName);
	    emp.setDesignation(desig);
	    boolean result = new EmployeeDAO().updateEmployee(emp);
	    return result;
	}
	
	   public boolean deleteEmployee(int empId) {
	        return new EmployeeDAO().deleteEmployee(empId);
	    }
	}
