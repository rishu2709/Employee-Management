package com.example.Employee.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Employee.Entity.IDCard;

public interface IDCardRepository extends JpaRepository<IDCard, Long> {

}