package com.example.JDBC_Basic.Contoller;

import com.example.JDBC_Basic.Modal.ProductClass;
import com.example.JDBC_Basic.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class ProductController {
    @Autowired
    private ProductService ser;

    @GetMapping("/")
    public String Home(){
        return "WELCOME TO JAVA SPRING HOME";
    }
    @GetMapping("/getproducts")
    public List<ProductClass> getProducts(){
        return  ser.getProducts();
    }

    @PostMapping("/postproducts")
    public void postProducts(@RequestBody ProductClass p){
        ser.postProducts(p);
    }
}
