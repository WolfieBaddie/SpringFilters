package com.t2404e.springfilters.dto;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponse {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Boolean active;
    private String categoryName; // thêm tên category
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
