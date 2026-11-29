package com.devsuperior.dscatalog.dto;

import com.devsuperior.dscatalog.entities.Product;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ProductCatalogCardDTO {

    @JsonProperty(index = 1)
    private Long id;
    @JsonProperty(index = 2)
    private String imgUrl;
    @JsonProperty(index = 3)
    private String name;
    @JsonProperty(index = 4)
    private Double price;

    public ProductCatalogCardDTO(Product product){
        id = product.getId();
        imgUrl = product.getImgUrl();
        name = product.getName();
        price = product.getPrice();
    }
}
