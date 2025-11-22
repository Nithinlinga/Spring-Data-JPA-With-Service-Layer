package com.cts;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.cts.enitity.Product;
import com.cts.service.ProductServiceImpl;

@SpringBootApplication
public class AppjpaApplication {

	public static void main(String[] args) {
//		ApplicationContext ctx= SpringApplication.run(AppjpaApplication.class, args);
//		
//		ProductServiceImpl productService=ctx.getBean(ProductServiceImpl.class);
//		Product product=new Product();
//		product.setName("nithin");
//		product.setPrice(123);
//		product.setRating(23);
//		System.out.println(product.toString());
		ApplicationContext ctx = SpringApplication.run(AppjpaApplication.class, args);
		   
		   ProductServiceImpl service = ctx.getBean(ProductServiceImpl.class);
		   
//		   Product product = new Product();
//		   product.setName("Demo"); product.setPrice(1234.89); product.setRating(10);
//		   product = service.addProduct(product);
//		   System.out.println("Product is added with Id : "+ product.getId());
		   List<Product> allProducts = service.getAllProducts(0,5); //
		   System.out.println("==================All Products =============================");
		   for (Product prod : allProducts) {
		       System.out.println(prod.toString());
		   }
//		   System.out.println("==================Between 1000 and 4000 =============================");
//		   List<Product> allProductsBetween = service.getAllProductBetweenPrice(1000, 4000);
//		   for (Product prod : allProductsBetween) {
//			   System.out.println(prod.toString());
//		   }
//		   List<Product> allProductsByName = service.getAllProductByName("ea");
//		   System.out.println("================== Product By name like =============================");
//		   for (Product prod : allProductsByName) {
//		       System.out.println(prod.toString());
//		   }


		   
		   System.exit(0);
		
	 }

}
