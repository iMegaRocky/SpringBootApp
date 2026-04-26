package ma.fs.universitemoulayismail.web;

import ma.fs.universitemoulayismail.entities.Product;
import ma.fs.universitemoulayismail.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Indique à Spring qu'il s'agit d'un Web Service REST
@RestController
public class ProductRestAPI {

    // Injection de dépendances pour accéder à la base de données
    @Autowired
    private ProductRepository productRepository;

    // Méthode pour consulter TOUS les produits
    @GetMapping("/products")
    public List<Product> products() {
        return productRepository.findAll();
    }

    // Méthode pour consulter UN SEUL produit grâce à son ID
    @GetMapping("/products/{id}")
    public Product product(@PathVariable Long id) {
        // Le @PathVariable indique que l'ID provient de l'URL
        return productRepository.findById(id).orElse(null);
    }
}
