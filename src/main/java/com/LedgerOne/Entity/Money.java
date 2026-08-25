package com.LedgerOne.Entity;

import java.text.NumberFormat;

public class Money {
    private long amountInCents;
    private String currency;

    public Money(String c,long a){

        this.currency=c;
       this.amountInCents=a;

    }




    public String getCurrency() {
        return currency;
    }

    public String getAmountInCents(){
        return NumberFormat.getCurrencyInstance().format(amountInCents);
    }

    public String getAmountRupee(){
       long rupee= amountInCents/100;
        return NumberFormat.getCurrencyInstance().format(rupee);
    }

    @Override
    public String toString() {
        return  getCurrency()+" In rupee ="+getAmountRupee()+" and in In paise =  "+getAmountInCents();
    }
}
