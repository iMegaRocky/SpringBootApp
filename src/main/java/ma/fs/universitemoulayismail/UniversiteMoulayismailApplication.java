package ma.fs.universitemoulayismail;

import ma.fs.universitemoulayismail.entities.Product;
import ma.fs.universitemoulayismail.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class UniversiteMoulayismailApplication implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    public static void main(String[] args) {
        SpringApplication.run(UniversiteMoulayismailApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

         productRepository.save(new Product(null, "Computer", 4300, 3));
         productRepository.save(new Product(null, "Printer", 1200, 4));
         productRepository.save(new Product(null, "Smartphone", 3200, 32));

        System.out.println("-----------------------------------");
        System.out.println("--- Recherche par mot-clé (C) ---");
        System.out.println("-----------------------------------");
        List<Product> productList = productRepository.findByNameContains("C");
        productList.forEach(p -> {
            System.out.println(p);
        });

        System.out.println("-----------------------------------");
        System.out.println("--- Recherche HQL par mot-clé (%C%) ---");
        System.out.println("-----------------------------------");
        List<Product> productList2 = productRepository.search("%C%");
        productList2.forEach(p -> {
            System.out.println(p);
        });

        System.out.println("-----------------------------------");
        System.out.println("--- Recherche par Prix (> 3000) ---");
        System.out.println("-----------------------------------");
        List<Product> productList3 = productRepository.findByPriceGreaterThan(3000);
        productList3.forEach(p -> {
            System.out.println(p);
        });

        System.out.println("-----------------------------------");
        System.out.println("--- Recherche HQL par Prix (> 3000) ---");
        System.out.println("-----------------------------------");
        List<Product> productList4 = productRepository.searchByPrice(3000);
        productList4.forEach(p -> {
            System.out.println(p);
        });
    }
}