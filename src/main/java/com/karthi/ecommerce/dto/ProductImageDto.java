package com.karthi.ecommerce.dto;

import lombok.*;

public class ProductImageDto {
    private String url;

    public ProductImageDto() {
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
