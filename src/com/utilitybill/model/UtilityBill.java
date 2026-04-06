package com.utilitybill.model;

import com.utilitybill.service.Billable;
public class UtilityBill implements Billable {
    private final String customerName;
    private final int previousReading;
    private final int currentReading;
    private final int unitsConsumed;
    private double totalAmount;
    private double taxAmount;

    public UtilityBill (String customerName,int previousReading,int currentReading){
        this.customerName = customerName;
        this.previousReading = previousReading;
        this.currentReading =currentReading;
        this.unitsConsumed = currentReading - previousReading;

    }

    public double calculateTotal() {
       int units = unitsConsumed;
       double amount = 0.0;
       if (units <=100){
           amount = units*1.0;
       }
       else if (units<=300){
           amount =(100*1.0)+(units-100)*2.0;
       }
       else{
           amount = (100*1.0)+(200*2.0)+(units-300)*5.0;
       }
       taxAmount = amount *0.10;
       totalAmount=amount+taxAmount ;
       return totalAmount;
    }
    public String generateReceipt(){
        return String.format(
                "\n=========== DIGITAL RECEIPT ===========\n" +
                        "Customer Name   : %s\n" +
                        "Previous Reading: %d\n" +
                        "Current Reading : %d\n" +
                        "Units Consumed  : %d\n" +
                        "Base AMount($)  :%.2f\n"+
                        "Tax(10%%) ($)   :%.2f\n"+
                        "Total Amount ($): %.2f\n" +
                        "=======================================\n",
                customerName,
                previousReading,
                currentReading,
                unitsConsumed,
                (totalAmount -taxAmount ),
                taxAmount,
                totalAmount
        );
    }
}
