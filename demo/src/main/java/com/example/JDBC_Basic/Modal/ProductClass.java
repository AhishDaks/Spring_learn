package com.example.JDBC_Basic.Modal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class ProductClass {

    @Id
    @GeneratedValue
    private int id;
    private String name;
    private int price;



}
