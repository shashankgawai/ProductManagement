package com.AadiJava22.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.AadiJava22.Entity.product;

@Repository
public interface ProRepo extends JpaRepository<product, Integer>{

}
