package com.backend_journey.inventry_management.service;


import com.backend_journey.inventry_management.dto.InventryRequestDto;
import com.backend_journey.inventry_management.dto.InventryResponseDto;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface InventryService {
    InventryResponseDto createInventry(InventryRequestDto inventryRequestDto);

    InventryResponseDto updateInventry(Long id, InventryRequestDto inventryRequestDto);

    @Transactional(readOnly = true)
    List<InventryResponseDto> getAllProducts();

    @Transactional(readOnly = true)
    InventryResponseDto getProductById(Long id);

    void deleteProductById(Long id);
}
