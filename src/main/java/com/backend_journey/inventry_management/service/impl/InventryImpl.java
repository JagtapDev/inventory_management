package com.backend_journey.inventry_management.service.impl;

import com.backend_journey.inventry_management.config.AppConfig;
import com.backend_journey.inventry_management.dto.InventryRequestDto;
import com.backend_journey.inventry_management.dto.InventryResponseDto;
import com.backend_journey.inventry_management.entity.Inventry;
import com.backend_journey.inventry_management.globalException.ResourceNotFoundException;
import com.backend_journey.inventry_management.repo.InventryRepo;
import com.backend_journey.inventry_management.service.InventryService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class InventryImpl implements InventryService {

    private final InventryRepo inventryRepo;

    // model mapper way
//    private final ModelMapper modelMapper;

//    @Override
//    public InventryResponseDto createInventry(InventryRequestDto inventryRequestDto) {
//        Inventry newInventry = modelMapper.map(inventryRequestDto, Inventry.class);
//        Inventry savedInventry = inventryRepo.save(newInventry);
//        return modelMapper.map(savedInventry, InventryResponseDto.class);
//    }

//    @Override
//    public InventryResponseDto updateInventry(Long id, InventryRequestDto inventryRequestDto) {
//        Inventry updateInventry = inventryRepo
//                .findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Inventry Product with id: " + id));
//        modelMapper.map(inventryRequestDto, updateInventry);
//        return modelMapper.map(updateInventry, InventryResponseDto.class);
//    }
//
//    @Transactional(readOnly = true)
//    @Override
//    public List<InventryResponseDto> getAllProducts(){
//       List<Inventry> inventryList = inventryRepo.findAll();
//       return inventryList
//               .stream()
//               .map(Inventry -> modelMapper.map(Inventry, InventryResponseDto.class))
//               .toList();
//    }
//    @Transactional(readOnly = true)
//    @Override
//    public InventryResponseDto getProductById(Long id){
//        Inventry inventry = inventryRepo.findById(id).orElseThrow(()->new ResourceNotFoundException
//                ("Inventry Product not found with id: " + id));
//        return modelMapper.map(inventry, InventryResponseDto.class);
//    }
//
//    @Override
//    public void deleteProductById(Long id){
//        Inventry inventry = inventryRepo.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Inventry Product not found with id: " + id));
//        inventryRepo.deleteById(id);
//    }

    // native way

    @Override
    public InventryResponseDto createInventry(InventryRequestDto inventryRequestDto) {
        Inventry inventry = AppConfig.toEntity(inventryRequestDto);
        Inventry savedInventry = inventryRepo.save(inventry);
        return AppConfig.toDto(savedInventry);
    }
    @Override
    public InventryResponseDto updateInventry(Long id, InventryRequestDto inventryRequestDto) {
        Inventry existingInventry = inventryRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        existingInventry.setProduct_name(inventryRequestDto.getProduct_name());
        existingInventry.setProduct_price(inventryRequestDto.getProduct_price());
        existingInventry.setProduct_quantity(inventryRequestDto.getProduct_quantity());
        existingInventry.setTotal_price(inventryRequestDto.getTotal_price());

        Inventry updatedInventry = inventryRepo.save(existingInventry);
        return AppConfig.toDto(updatedInventry);
    }

    @Transactional(readOnly = true)
    @Override
    public List<InventryResponseDto> getAllProducts() {
       return inventryRepo.findAll()
               .stream()
               .map(AppConfig::toDto)
               .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public InventryResponseDto getProductById(Long id) {
        Inventry inventry = inventryRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        return AppConfig.toDto(inventry);
    }

    @Override
    public void deleteProductById(Long id) {
        Inventry inventry = inventryRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inventry Product not found with id: " + id));
        inventryRepo.delete(inventry);
    }
}
