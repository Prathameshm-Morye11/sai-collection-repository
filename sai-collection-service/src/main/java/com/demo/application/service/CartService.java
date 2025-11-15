package com.demo.application.service;

import java.util.Map;

import com.demo.application.entity.Cart;

public interface CartService {

	public Cart createCart(String userId);

	public Cart findCartListById(String userId);

	public Cart updateCartList(String id, Map<String, Object> fieldsToUpdate, String req_user_id);

	public Cart removeCartListItem(String cartListId, String productCode);

}
