package com.example.JDBC_Basic.Service;

import com.example.JDBC_Basic.Modal.ProductClass;
import com.example.JDBC_Basic.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepo repo;

    public List<ProductClass> getProducts(){
        return repo.findAll();
    }

    public void postProducts(ProductClass p){
        repo.save(p);
    }
}
