package com.demo.application.bean;

import java.util.List;

import com.demo.application.entity.Wishlist_items;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldNameConstants
public class WishListUResBean {

	private List<Wishlist_items> wishlist_items;
}
