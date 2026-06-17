package com.example.demo_mysql.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo_mysql.model.ContaBancaria;

public interface ContaBancariaRepository extends JpaRepository<ContaBancaria, Long> {

}