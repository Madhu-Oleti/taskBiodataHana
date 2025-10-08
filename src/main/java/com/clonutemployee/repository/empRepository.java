package com.clonutemployee.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.clonutemployee.entities.empDtls;

public interface empRepository extends JpaRepository<empDtls, Integer>{

}
