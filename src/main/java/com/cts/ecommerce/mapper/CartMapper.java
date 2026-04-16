package com.cts.ecommerce.mapper;

import com.cts.ecommerce.dto.CartItemResponse;
import com.cts.ecommerce.dto.CartResponse;
import com.cts.ecommerce.dto.ProductResponse;
import com.cts.ecommerce.model.Cart;
import com.cts.ecommerce.model.CartItem;
import com.cts.ecommerce.model.Product;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CartMapper {

    // Map Cart → CartResponse
    @Mapping(source = "id", target = "cartId")
    @Mapping(source = "items", target = "items")
    @Mapping(target = "totalPrice", expression = "java(calculateTotalPrice(cart))")
    CartResponse toDto(Cart cart);

    // Map Cart → CartResponse (alias for toDto)
    @Mapping(source = "id", target = "cartId")
    @Mapping(source = "items", target = "items")
    @Mapping(target = "totalPrice", expression = "java(calculateTotalPrice(cart))")
    CartResponse toCartResponse(Cart cart);

    // Map CartItem → CartItemResponse
    @Mapping(source = "id", target = "cartItemId")
    @Mapping(source = "product.id", target = "productId")
    @Mapping(source = "product.name", target = "productName")
    @Mapping(source = "product.price", target = "price")
    @Mapping(source = "product.stock", target = "stock")
    CartItemResponse toCartItemResponse(CartItem item);

    List<CartItemResponse> toCartItemResponses(List<CartItem> items);

    // Helper method to compute total price
    default double calculateTotalPrice(Cart cart) {
        if (cart == null || cart.getItems() == null) return 0.0;
        return cart.getItems().stream()
                .mapToDouble(item -> item.getQuantity() * item.getProduct().getPrice())
                .sum();
    }
}
