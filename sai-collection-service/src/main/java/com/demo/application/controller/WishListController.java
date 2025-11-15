package com.demo.application.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.application.bean.FindCartReqBean;
import com.demo.application.bean.WishListUReqBean;
import com.demo.application.bean.WishListUResBean;
import com.demo.application.entity.Users;
import com.demo.application.entity.Wishlist;
import com.demo.application.entity.Wishlist_items;
import com.demo.application.service.UserService;
import com.demo.application.service.WishListService;

@RestController
@RequestMapping("/wishListController")
public class WishListController {

	@Autowired
	private UserService userService;

	@Autowired
	private WishListService wishListService;

	@PostMapping("/findWishListByUserId")
	public Wishlist findCartByUserId(@RequestBody FindCartReqBean requestData) throws IllegalAccessException {

		Users req_user = validateUser(requestData.getReq_user_id());
		Users user = validateUser(requestData.getUser_id());

		Wishlist wishList = wishListService.findWishListById(user.getId());

		return wishList;

	}

	@PostMapping("/updateWishList")
	public WishListUResBean updateWishList(@RequestBody WishListUReqBean requestData) throws IllegalAccessException {

		Users req_user = validateUser(requestData.getReq_user_id());
		Users user = validateUser(requestData.getUser_id());

		Wishlist wishList = wishListService.findWishListById(user.getId());
		WishListUResBean wLResBean = new WishListUResBean();
		if (wishList != null) {
			Wishlist_items wLItems = new Wishlist_items();
			wLItems.setPrice(requestData.getPrice());
			wLItems.setProduct_code(requestData.getProduct_code());
			wLItems.setProduct_name(requestData.getProduct_name());
			wLItems.setQauntity(requestData.getQauntity());
			List<Wishlist_items> lstItems = wishList.getWishlist_items();
			lstItems.add(wLItems);
			Map<String, Object> fieldsToUpdate = new HashMap<>();
			fieldsToUpdate.put(Wishlist.Fields.wishlist_items, lstItems);

			wishList = wishListService.updateWishListList(wishList.getId(), fieldsToUpdate,
					requestData.getReq_user_id());

			wLResBean.setWishlist_items(wishList.getWishlist_items());
		}

		return wLResBean;

	}

	@PostMapping("/removeWishListItem")
	public WishListUResBean removeWishListItem(@RequestBody WishListUReqBean requestData)
			throws IllegalAccessException {

		Users req_user = validateUser(requestData.getReq_user_id());
		Users user = validateUser(requestData.getUser_id());

		Wishlist updatedWishList = null;
		if (user != null) {
			updatedWishList = wishListService.removeWishListItem(requestData.getWishList_id(),
					requestData.getProduct_code());
		} else {
			throw new IllegalAccessException("Invalid User Id");
		}

		WishListUResBean wishListUResBean = new WishListUResBean();

		wishListUResBean.setWishlist_items(updatedWishList.getWishlist_items());
		return wishListUResBean;

	}

	public Users validateUser(String userId) throws IllegalAccessException {

		Users user = userService.findById(userId);
		if (user == null) {
			throw new IllegalAccessException("Invalid in_user_id");
		}

		return user;
	}
}
