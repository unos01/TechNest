package com.technest.dto;

import lombok.*;

import java.util.List;

import com.technest.models.CartItem;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CartResponseDto {
    private List<CartItem> items;
    private double totalPrice;
}
