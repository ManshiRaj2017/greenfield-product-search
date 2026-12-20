package com.greenfield.search.config;

import com.greenfield.search.model.Product;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.data.mongodb.core.MongoTemplate;

import java.util.ArrayList;
import java.util.List;

@Component
public class ProductDataInitializer implements CommandLineRunner {

    private final MongoTemplate mongoTemplate;

    public ProductDataInitializer(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @Override
    public void run(String... args) {

    	long count = mongoTemplate
    	        .getCollection("products")
    	        .countDocuments();

    	System.out.println("Connected Database: "
    	        + mongoTemplate.getDb().getName());

    	System.out.println("Products Collection Count: " + count);

    	if (count > 0) {
    	    System.out.println("Products already exist.");
    	    return;
    	}

        List<Product> products = new ArrayList<>();

        String[] categories = {"TOOLS", "OFFICE", "ELECTRONICS"};

        for (int i = 1; i <= 50000; i++) {
            String name = String.format("Item %05d", i);

            products.add(new Product(
                    String.format("ITEM-%05d", i),
                    name,
                    name.toLowerCase(),
                    categories[(i - 1) % 3],
                    1000 + i,
                    true
            ));
        }

        products.add(new Product("FIX-001", "Alpha Drill", "alpha drill", "TOOLS", 2500, true));
        products.add(new Product("FIX-002", "Alpha Drill", "alpha drill", "TOOLS", 3000, true));
        products.add(new Product("FIX-003", "Alpha Driver", "alpha driver", "TOOLS", 1500, true));
        products.add(new Product("FIX-004", "Alpha Hidden", "alpha hidden", "TOOLS", 2000, false));
        products.add(new Product("FIX-005", "A+B Adapter", "a+b adapter", "ELECTRONICS", 1800, true));
        products.add(new Product("FIX-006", "AB Adapter", "ab adapter", "ELECTRONICS", 1900, true));
        products.add(new Product("FIX-007", "Alpha Notebook", "alpha notebook", "OFFICE", 1200, true));

        mongoTemplate.insert(products, Product.class);

        System.out.println("Inserted " + products.size() + " products.");
    }
}