package com.LedgerOne;

import com.LedgerOne.Entity.Invoice;
import com.LedgerOne.Entity.Money;

import java.math.BigDecimal;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
  IO.println("Wlecome to LedgerOne");

  IO.println("1- add Invoice\n 2-list\n3-exit ");

  byte n =0;
  Invoice i=new Invoice();

  while (n<3){
      n =Byte.parseByte(IO.readln("Enter the menu "));

      if(n==1){
           String name =IO.readln("Enter the name : ");
          BigDecimal price =new BigDecimal(IO.readln("Enter the price : "));
          i.setProductName(name);
          i.setPrice(price);

      } else if (n==2) {
          System.out.println(i.toString());

      }else {
          n=3;
          IO.println("Thanks for choosing ledger one");
      }

  }
    }
}
