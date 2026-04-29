package com.btvn.ex4.repository;

import com.btvn.ex4.model.Product;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Transactional
    @Query("""
        UPDATE Product p
        SET p.price = p.price - (p.price * :discount / 100)
        WHERE p.category = :categoryName
        AND p.status = 'ACTIVE'
    """)
    int discountByCategory(
            @Param("categoryName") String categoryName,
            @Param("discount") Double discount
    );
}