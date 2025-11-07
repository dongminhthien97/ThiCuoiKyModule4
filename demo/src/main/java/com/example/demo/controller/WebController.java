
package com.example.demo.controller;

import com.example.demo.service.ICategoryService;
import com.example.demo.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class WebController {

    @Autowired
    private IProductService productService;

    @Autowired
    private ICategoryService categoryService;

    @GetMapping("/products")
    public String products(Model model, @RequestParam(name = "page", defaultValue = "0") int page) {
    model.addAttribute("productsPage", productService.findAll(PageRequest.of(page, 5)));
    model.addAttribute("categories", categoryService.findAll());
    return "product/list";
    }
}
