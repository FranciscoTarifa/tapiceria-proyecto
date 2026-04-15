package com.tapiceria.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PortfolioDTO {
    private Long id;
    private String title;
    private String description;
    private String clientName;
    private java.util.List<String> imageUrls;
}