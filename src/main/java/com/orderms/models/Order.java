package com.orderms.models;

public class Order {

    private long id;

    private String customer;

    private String product;

    private int quantity;

    private double price;

    private String status;

    public Order(){}

    public Order(

            long id,

            String customer,

            String product,

            int quantity,

            double price,

            String status

    ){

        this.id=id;

        this.customer=customer;

        this.product=product;

        this.quantity=quantity;

        this.price=price;

        this.status=status;

    }

    public long getId(){
        return id;
    }

    public String getCustomer(){
        return customer;
    }

    public String getProduct(){
        return product;
    }

    public int getQuantity(){
        return quantity;
    }

    public double getPrice(){
        return price;
    }

    public String getStatus(){
        return status;
    }

}