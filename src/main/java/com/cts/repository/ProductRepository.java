package com.cts.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.cts.enitity.Product;

public interface ProductRepository extends JpaRepository<Product,Integer>{
	@Query("select product from Product product where product.price between ?1 and ?2")
	public List<Product> findByPriceBetween(int minPrice,int maxPrice);
	@Query("select product from Product product where product.name like %?1% ")
	public List<Product> findByNameContaining(String name);

}
