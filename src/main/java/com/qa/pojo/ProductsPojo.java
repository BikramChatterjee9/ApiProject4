package com.qa.pojo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductsPojo {

    public int id;
    public String title;
    public double price;
    public String description;
    public String category;
    public String image;
    public Rating rating;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public class Rating{
        public double rate;
        public int count;
    }



}
