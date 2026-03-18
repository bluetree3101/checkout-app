package com.example.checkout_app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

@Controller
public class CheckoutController {
    @Autowired
    private Checkout checkout;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("total", checkout.getTotal());
        model.addAttribute("history", checkout.getHistory());
        model.addAttribute("taxAmount", checkout.getTaxAmount());
        model.addAttribute("totalWithTax", checkout.getTotalWithTax());
        model.addAttribute("profit", checkout.getProfit());
        model.addAttribute("saleCount", checkout.getSaleCount());
        return "index";
    }

    @PostMapping("/add")
    public String add(@RequestParam int amount, @RequestParam int cost) {
        checkout.addSale(amount, cost);
        return "redirect:/";
    }

}
