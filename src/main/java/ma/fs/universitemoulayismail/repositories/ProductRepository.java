package ma.fs.universitemoulayismail.repositories;

import ma.fs.universitemoulayismail.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // 1. Recherche avec les conventions de nommage Spring Data
    List<Product> findByNameContains(String mc);
    List<Product> findByPriceGreaterThan(double price);

    // 2. Recherche avec l'annotation @Query et le code HQL
    @Query("select p from Product p where p.name like :x")
    List<Product> search(@Param("x") String mc);

    @Query("select p from Product p where p.price > :x")
    List<Product> searchByPrice(@Param("x") double price);
}