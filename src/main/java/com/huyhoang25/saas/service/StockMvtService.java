package com.huyhoang25.saas.service;

import com.huyhoang25.saas.common.PageResponse;
import com.huyhoang25.saas.request.StockMvtRequest;
import com.huyhoang25.saas.response.StockMvtResponse;

public interface StockMvtService extends BasicService<StockMvtRequest, StockMvtResponse> {

    PageResponse<StockMvtResponse> findAllByProductId(final String productId, final int page, final int size);
}