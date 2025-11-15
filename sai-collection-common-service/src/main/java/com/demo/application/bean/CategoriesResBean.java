package com.demo.application.bean;

import java.io.Serializable;
import java.util.List;

import com.demo.application.entity.Sub_Categories;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class CategoriesResBean implements Serializable {
	/**
	* 
	*/
	private static final long serialVersionUID = 7057083250265396183L;
	private String message;
}
