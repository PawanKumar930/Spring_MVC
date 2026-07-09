package com.pw.service;

import java.util.List;

import com.pw.entity.Employee;
import com.pw.viewobj.EmployeeVO;

public interface IEmployeeService {
   public String addEmployee(EmployeeVO empVo);
   public List<EmployeeVO> featchAllEmp();
  public  Employee getEmployeeById(Integer id);
public String updateEmployee(EmployeeVO empVo);
public String deleteEmployee(Integer id);
}
