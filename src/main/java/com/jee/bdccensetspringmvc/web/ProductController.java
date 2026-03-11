package com.jee.bdccensetspringmvc.web;

import com.jee.bdccensetspringmvc.entities.Product;
import com.jee.bdccensetspringmvc.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List; // <-- important !

@Controller
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/index")
    public String index(Model model){
        List<Product> products = productRepository.findAll(); // utilise java.util.List
        model.addAttribute("productsList", products);
        return "products"; // Assure-toi que ton fichier s'appelle products.html
    }

    @GetMapping("/delete")
    public String delete(@RequestParam(name="id") Long id){
        productRepository.deleteById(id);
        return "redirect:/index";
    }
}