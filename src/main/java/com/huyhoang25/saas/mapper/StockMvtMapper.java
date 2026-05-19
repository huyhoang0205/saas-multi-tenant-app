package com.huyhoang25.saas.mapper;

import org.springframework.stereotype.Component;

import com.huyhoang25.saas.entity.Product;
import com.huyhoang25.saas.entity.StockMvt;
import com.huyhoang25.saas.request.StockMvtRequest;
import com.huyhoang25.saas.response.StockMvtResponse;

@Component
public class StockMvtMapper {

    public StockMvt toEntity(final StockMvtRequest request) {
        return StockMvt.builder()
                .dateMvt(request.getDateMvt())
                .comment(request.getComment())
                .typeMvt(request.getTypeMvt())
                .quantity(request.getQuantity())
                .product(Product.builder()
                        .id(request.getProductId())
                        .build())
                .deleted(false)
                .build();
    }

    public StockMvtResponse toResponse(final StockMvt entity) {
        return StockMvtResponse.builder()
                .id(entity.getId())
                .dateMvt(entity.getDateMvt())
                .comment(entity.getComment())
                .typeMvt(entity.getTypeMvt())
                .quantity(entity.getQuantity())
                .build();
    }
}
