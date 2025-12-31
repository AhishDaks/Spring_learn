package com.example.JDBC_Basic.Repository;

import com.example.JDBC_Basic.Modal.ProductClass;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<ProductClass,Integer> {
}
