package com.jihed.carmicroservice.service;


import com.jihed.carmicroservice.dto.MarqueDto;
import org.springframework.stereotype.Component;

@Component
public class MarqFallBack implements APIClient {

    @Override
    public MarqueDto getMarByCode(String marqueCode) {
        return null;
    }
}
