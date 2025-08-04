package com.example.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.entity.Product;
import com.example.rept.ProductRepository;



@Controller
public class ProductController {

    @Autowired
	ProductRepository productRepository;

    @GetMapping("/edit")
    public String edit(@RequestParam("id") Integer id, Model model)
    {
    	Optional<Product> byId = productRepository.findById(id);
    	if(byId.isPresent())
    	{
    		Product existingProduct = byId.get();
    		model.addAttribute("product", existingProduct);
    	}
    
    	return "product-form";
    }
	
	
	@GetMapping("/delete")
	public String deleteById(@RequestParam("id") Integer id, Model model)
	{
		productRepository.deleteById(id);
		model.addAttribute("products", productRepository.findAll());
		return "products";
	}
	
	@GetMapping("/products")
	public String getAllProducts(Model model)
	{
		
		model.addAttribute("products", productRepository.findAll());
		return "products";
	}
	
	
	@GetMapping("/")
	public String getForm(Model model)
	{
		Product product = new Product();
		
		model.addAttribute("product", new Product());
		return "product-form";
	}
	 
	
	@PostMapping("/save")
	public String save(@Validated Product product, BindingResult result, Model model)
	{
		if(result.hasErrors())
		{
			System.err.println(result);
			return "product-form";
		}
		productRepository.save(product);  //update  //null  // new id bnata h.
		System.err.println(product);
		
		model.addAttribute("msg", "Product saved successfully");
		return "product-form";
	}

}
