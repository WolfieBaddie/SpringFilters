package com.t2404e.springfilters.dto;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductRequest {
    private String name;
    private String description;
    private Long categoryId;
    private BigDecimal minPrice;
    private BigDecimal maxPrice;
    private BigDecimal price;
    private Boolean active;
    private LocalDateTime fromDate;
    private LocalDateTime toDate;
    private String sortBy;
    private String sortDir;
    private Integer page;
    private Integer size;
}