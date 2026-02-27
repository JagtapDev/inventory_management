package com.backend_journey.inventry_management.config;

import com.backend_journey.inventry_management.dto.InventryRequestDto;
import com.backend_journey.inventry_management.dto.InventryResponseDto;
import com.backend_journey.inventry_management.entity.Inventry;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    // this is automatic mapping means modelmapper way
//    @Bean
//    public ModelMapper modelMapper() {
//        return new ModelMapper();
//    }

    // this is a manual way means native way
    // RequestDto → Entity (for create/update)
    public static Inventry toEntity(InventryRequestDto inventryRequestDto) {
        Inventry inventry = new Inventry();
        inventry.setProduct_name(inventryRequestDto.getProduct_name());
        inventry.setProduct_price(inventryRequestDto.getProduct_price());
        inventry.setProduct_quantity(inventryRequestDto.getProduct_quantity());
        inventry.setTotal_price(inventryRequestDto.getTotal_price());
        return inventry;
    }

    // Entity → ResponseDto (for returning data)
    public static InventryResponseDto toDto(Inventry inventry) {
        InventryResponseDto inventryResponseDto = new InventryResponseDto();
        inventryResponseDto.setProduct_id(inventry.getProduct_id());
        inventryResponseDto.setProduct_name(inventry.getProduct_name());
        inventryResponseDto.setProduct_price(inventry.getProduct_price());
        inventryResponseDto.setProduct_quantity(inventry.getProduct_quantity());
        inventryResponseDto.setTotal_price(inventry.getTotal_price());
        return inventryResponseDto;
    }
}
