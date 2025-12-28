package com.seowon.coding.dto;

import java.util.List;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class OrderRequestDto {
    private final String customerName;
    private final String customerEmail;
    private final List<Long> productIds;
    private final List<Integer> quantities;
}
