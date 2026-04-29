package com.btvn.ex4.service;

import com.btvn.ex4.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public String discountProducts(String categoryName, Double discountPercentage) {

        // Bẫy 1
        if (discountPercentage == null ||
                discountPercentage < 0 ||
                discountPercentage > 100) {

            throw new RuntimeException(
                    "Phần trăm giảm giá phải từ 0 đến 100"
            );
        }

        int updatedRows =
                productRepository.discountByCategory(
                        categoryName,
                        discountPercentage
                );

        // Bẫy 2
        if (updatedRows == 0) {
            return "Không tìm thấy sản phẩm nào để cập nhật";
        }

        return "Cập nhật thành công "
                + updatedRows +
                " sản phẩm";
    }
}