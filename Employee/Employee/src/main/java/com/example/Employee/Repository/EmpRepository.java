package com.example.Employee.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Employee.Entity.EmpEntity;

public interface EmpRepository extends JpaRepository<EmpEntity, Integer> {

}