package com.tradehub.service;

import com.tradehub.models.CartDTO;
import com.tradehub.models.CartItem;

public interface CartItemService {
	
	public CartItem createItemforCart(CartDTO cartdto);
	
}

