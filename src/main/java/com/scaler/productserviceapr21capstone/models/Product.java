package com.scaler.productserviceapr21capstone.models;

import lombok.*;

@Getter
@Setter
//@Entity
public class Product //extends Base
{
    private long id;
    private String name;
    private double price;
    private String description;
    private String imageUrl;
    //@ManyToOne
    private Category category;
}

