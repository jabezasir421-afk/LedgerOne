package com.LedgerOne.Entity;

import java.math.BigDecimal;

public class Invoice {

   private int id;
   private int nextId =1;
   private String productName;
  private  BigDecimal price;

    public String toString(){
        return "InvoiceId : "+ id +" name : "+productName+" price :"+price;
    }

public void setProductName(String name){
        if(name.isEmpty()||name.isBlank()){
            System.out.println("Name cannot be empty");

        }else {
            this.productName = name;
        }
}

public void setPrice(BigDecimal price){
        if(price.compareTo(BigDecimal.ZERO)<0){
            System.out.println("price cannot be empty or zero");
        }else {
            this.price=price;
        }
}

    public Invoice(String pn,BigDecimal price){
        this.price=price;
        this.productName=pn;
        id=nextId;
        nextId++;
    }

    public Invoice(){
        id = nextId;
        nextId++;
    }
}
