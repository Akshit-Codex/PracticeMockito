package com.scaler.productserviceapr21capstone.models;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
//@Entity
public class Category //extends Base
{
//    @OneToMany(mappedBy = "category")
//    List<Product> products;
    private long id;
    private String name;
}
