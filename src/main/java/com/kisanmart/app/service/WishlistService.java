package com.kisanmart.app.service;

import java.util.List;
import com.kisanmart.app.dto.WishlistItemDto;

public interface WishlistService {
    void add(WishlistItemDto dto);
    List<WishlistItemDto> getByCustomer(Long customerId);
    void remove(Long id);
}
