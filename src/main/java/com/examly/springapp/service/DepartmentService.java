package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.Department;

public interface DepartmentService {

    Page<Department> getDepartmentsWithPagination(int pageNumber, int pageSize);
    Department saveDepartment(Department department);
    List<Department> getAllDepartments();
    Department getDepartmentById(Integer id);
    Department updateDepartment(Integer id, Department department);
    void deleteDepartment(Integer id);
} 