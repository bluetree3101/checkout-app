package com.example.checkout_app;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class Checkout {
    private int total;
    private int totalCost;
    private double taxRate;
    private List<SaleEntry> history;

public Checkout(){
    this.total = 0;
    this.totalCost = 0;
    this.taxRate = 1.10;
    this.history = new ArrayList<>();

}

public void addSale(int amount, int cost){
    this.total += amount;
    this.totalCost += cost;
    this.history.add(new SaleEntry(amount, cost));
}

public int getTotal(){
    return this.total;
}

public int getTotalCost(){
    return this.totalCost;
}

public double getTaxRate(){
    return this.taxRate;
}

public List<SaleEntry> getHistory(){
    return this.history;
}   

public int getTaxAmount(){
    return (int)(total * (taxRate - 1));
}
    

public int getTotalWithTax(){  
    return (int)(total * taxRate);
}

public int getProfit() {
    return total - totalCost;
}
    
public int getSaleCount(){
    return history.size();
}

}