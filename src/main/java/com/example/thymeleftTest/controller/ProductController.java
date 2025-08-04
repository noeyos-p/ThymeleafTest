package com.example.thymeleftTest.controller;

import com.example.thymeleftTest.dto.IveMember;
import com.example.thymeleftTest.dto.Product;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/product")
public class ProductController {
    @GetMapping("info")
    public String product(Model model) {
        Product product = new Product();
        product.setName("콜라");
        product.setPrice(1000);
        product.setStock(10);
        model.addAttribute("product", product);

        Product product_ = new Product();
        product_.setName("사이다");
        product_.setPrice(1200);
        product_.setStock(7);
        model.addAttribute("product_", product_);

        Map<String, Product> map = new HashMap<>();
        Product c1 = new Product("콜라", 1000, 10);
        map.put("c1", c1);
        Product c2 = new Product("사이다", 1200, 7);
        map.put("c2", c2);
        model.addAttribute("map", map);
        return "/product/product_info";
    }
}
