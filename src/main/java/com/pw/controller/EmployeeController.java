package com.pw.controller;
import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.pw.entity.Employee;
import com.pw.service.IEmployeeService;
import com.pw.viewobj.EmployeeVO;

@Controller
public class EmployeeController {

	
    private final IEmployeeService empservice;

    @Autowired
    public EmployeeController(IEmployeeService empservice) {
        this.empservice = empservice;
    }

    @GetMapping("/")
    public String showForm(@ModelAttribute("employee") EmployeeVO empVo){
        return "form";
    }

    @PostMapping("/save")
    public String saveForm( RedirectAttributes attrs, @ModelAttribute("employee") EmployeeVO empVo) {
        	
        String msg = empservice.addEmployee(empVo);
        attrs.addFlashAttribute("resultmsg",msg);
        return "redirect:show_result";
    }
    
    @GetMapping("/show_result")
    public String showResult(Map<String,Object> map) {
    	 List<EmployeeVO> allEmp = empservice.featchAllEmp();
    	 map.put("empList", allEmp);
    	return "result";
    }
    
    @GetMapping("/edit_employee")
    public String editEmployee(@RequestParam("empid")Integer empid,@ModelAttribute("employee") EmployeeVO empVo) {
    	Employee emp = empservice.getEmployeeById(empid);
    	BeanUtils.copyProperties(emp, empVo);
    	return "updated_form";
    }
    
    @PostMapping("/edit_employee")
    public String saveUpdatedEmployee(RedirectAttributes attrs,@ModelAttribute("employee") EmployeeVO empVo) {
    	String msg = empservice.updateEmployee(empVo);
    	attrs.addFlashAttribute("resultmsg",msg);
    	return "redirect:show_result";
    }
    
    @GetMapping("/delete")
    public String deleteEmployee(RedirectAttributes attrs,@RequestParam("empid")Integer empid) {
    	
    	String msg = empservice.deleteEmployee(empid);
    	attrs.addFlashAttribute("resultmsg", msg);
    	 return "redirect:show_result";
    }

}