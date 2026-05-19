package com.huyhoang25.saas.service;

import com.huyhoang25.saas.common.PageResponse;

public interface BasicService<I, O> {
    void create(final I request);

    void update(final String id, final I request);

    PageResponse<O> findAll(final int page, final int size);

    O findById(final String id);

    void delete(final String id);
}
