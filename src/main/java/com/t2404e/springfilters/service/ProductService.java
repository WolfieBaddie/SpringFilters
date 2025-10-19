package com.t2404e.springfilters.service;

import com.t2404e.springfilters.dto.ProductResponse;
import com.t2404e.springfilters.entity.Product;
import com.t2404e.springfilters.mapper.ProductMapper;
import com.t2404e.springfilters.repository.ProductRepository;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Predicate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public Page<ProductResponse> filterProducts(String name, Double minPrice, Double maxPrice, Long categoryId,
                                                String sortField, String sortDirection, int page, int size) {

        // Xây dựng Specification cho lọc
        Specification<Product> spec = (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (name != null && !name.isEmpty()) {
                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
            }
            if (minPrice != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("price"), minPrice));
            }
            if (maxPrice != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("price"), maxPrice));
            }
            if (categoryId != null) {
                Join<Object, Object> categoryJoin = root.join("category", JoinType.INNER);
                predicates.add(criteriaBuilder.equal(categoryJoin.get("id"), categoryId));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };

        // Xử lý sắp xếp
        Sort sort = Sort.by(sortField != null ? sortField : "id");
        sort = "asc".equalsIgnoreCase(sortDirection) ? sort.ascending() : sort.descending();

        // Phân trang
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Product> pageResult = productRepository.findAll(spec, pageable);

        return pageResult.map(ProductMapper::toResponse);
    }
}
