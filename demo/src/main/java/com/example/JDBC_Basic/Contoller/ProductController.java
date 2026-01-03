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

    @PostMapping("/postproduct")
    public void postProduct(@RequestBody ProductClass p){
        ser.postProduct(p);
    }

    @PostMapping("/postproducts")
    public void postMultipleproducts(@RequestBody List<ProductClass> p){
        ser.postProducts(p);
    }

    @PutMapping("/editproducts/{id}")
    public void editProductWithId(@PathVariable int id,@RequestBody ProductClass body) throws Exception{
        ser.editProductWithId(id,body);
    }

}
