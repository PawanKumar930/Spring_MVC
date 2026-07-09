package com.pw.viewobj;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class EmployeeVO {
	private Integer employeeId;
	private String employeeName;
	private Double empSalary;
	private Double experience;
	private String  department;
}
