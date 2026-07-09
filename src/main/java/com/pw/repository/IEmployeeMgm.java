package com.pw.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pw.entity.Employee;

public interface IEmployeeMgm extends JpaRepository<Employee, Integer> {

}
