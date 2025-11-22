package com.cts.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.cts.enitity.Product;
import com.cts.repository.ProductRepository;

@Repository
public class ProductDAO {
	@Autowired
	private ProductRepository productRepo;
	
	public Product addProducts(Product product) {
		return productRepo.save(product);
	}
//	public List<Product> getAllProducts() {
//		return productRepo.findAll(Sort.by("price"));
//	}
	public List<Product> getAllProductBetweenPrice(int minPrice,int maxPrice){
		return productRepo.findByPriceBetween(minPrice, maxPrice);
	}
	public List<Product> getAllProductByName(String name){
		return productRepo.findByNameContaining(name);
	}
//	public List<Product> getProductsOrderByPrice(){
//		return productRepo.findAll()
//	}
	
	public Page<Product> getAllProducts(int page,int size){
		
		Pageable pageable=PageRequest.of(page, size,Sort.by("price"));  
		return productRepo.findAll(pageable);
	}

}
