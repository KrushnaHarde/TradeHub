package com.tradehub.service;

import java.util.List;

import com.tradehub.controller.ProductNotFound;
import com.tradehub.exception.CartItemNotFound;
import com.tradehub.models.Cart;
import com.tradehub.models.CartDTO;
import com.tradehub.models.CartItem;




public interface CartService {
	
	public Cart addProductToCart(CartDTO cart, String token) throws CartItemNotFound;
	public Cart getCartProduct(String token);
	public Cart removeProductFromCart(CartDTO cartDto,String token) throws ProductNotFound;
//	public Cart changeQuantity(Product product,Customer customer,Integer quantity);
	
	public Cart clearCart(String token);
	
}

