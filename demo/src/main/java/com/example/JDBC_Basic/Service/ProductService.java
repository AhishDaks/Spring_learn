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

    public void postProduct(ProductClass p){
        repo.save(p);
    }


    public void postProducts(List<ProductClass> p){
        for(ProductClass i:p){
            repo.save(i);
        }
    }

    public void editProductWithId(int id,ProductClass p) throws Exception{
        ProductClass product=repo.findById(id).orElse(new ProductClass());
        if(product.getId()!=0){
            product.setName(p.getName());
            product.setPrice(p.getPrice());
            repo.save(product);

        }
        else{
            throw new Exception("No Matching id product found");
        }

    }
}
