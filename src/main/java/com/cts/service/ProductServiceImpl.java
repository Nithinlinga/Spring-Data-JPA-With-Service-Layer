package com.cts.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cts.dao.ProductDAO;
import com.cts.enitity.Product;

@Service
public class ProductServiceImpl {
	
	@Autowired
	private ProductDAO pr;
	
	public Product addProduct(Product product) {
		return pr.addProducts(product);
	}
	public List<Product> getAllProducts(int page,int size) {
		return pr.getAllProducts(page,size).getContent(); //converting pageable to list
	}
	public List<Product> getAllProductBetweenPrice(int minPrice,int maxPrice){
		return pr.getAllProductBetweenPrice(minPrice, maxPrice);
	}
	public List<Product> getAllProductByName(String name){
		return pr.getAllProductByName(name);
	}

}
