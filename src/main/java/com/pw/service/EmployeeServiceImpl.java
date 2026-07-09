package com.pw.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.pw.entity.Employee;
import com.pw.exceptions.CustomerNotFoundException;
import com.pw.repository.IEmployeeMgm;
import com.pw.viewobj.EmployeeVO;


@Service
public class EmployeeServiceImpl implements IEmployeeService {

    private final IEmployeeMgm emprepo;

    // Constructor Injection
    public EmployeeServiceImpl(IEmployeeMgm emprepo) {
        this.emprepo = emprepo;
    }

    @Override
    public String addEmployee(EmployeeVO empVo) {
           Employee emp = new Employee();
    	BeanUtils.copyProperties(empVo, emp);
        Employee savedEmployee = emprepo.save(emp);
        return savedEmployee.getEmployeeId() + " Employee Saved Successfully";
        
    }

	@Override
	public List<EmployeeVO> featchAllEmp() {
		List<Employee> list= emprepo.findAll();
		List<EmployeeVO> empVOlist=new ArrayList();
		  for (Employee emp : list) {
		        EmployeeVO vo = new EmployeeVO();
		        BeanUtils.copyProperties(emp, vo);
		        empVOlist.add(vo);
		    }
		return empVOlist;
	}
	
	@Override
public Employee getEmployeeById(Integer id) {
		 Employee emp=emprepo.findById(id).orElseThrow(()->new CustomerNotFoundException("Customer not Found"));
		return emp;
	}

	@Override
	public String updateEmployee(EmployeeVO empVo) {
		System.out.println(empVo.getEmployeeId());
		Employee employee = emprepo.findById(empVo.getEmployeeId()).orElseThrow(()->new CustomerNotFoundException("Invalid Id"));
		//Copy properties form VIEWObject to Entity
		BeanUtils.copyProperties(empVo, employee);
		// call save method
		emprepo.save(employee);
		
		return employee.getEmployeeId()+ " Employee Updated";
	}
	@Override
	public String deleteEmployee(Integer id) {
		System.out.println("EmployeeServiceImpl.deleteEmployee()");
		emprepo.deleteById(id);
		return "Employee Delete";
	}
	
}