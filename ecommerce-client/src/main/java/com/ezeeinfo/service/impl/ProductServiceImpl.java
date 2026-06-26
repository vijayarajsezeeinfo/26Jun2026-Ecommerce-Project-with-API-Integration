package com.ezeeinfo.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ezeeinfo.config.ProductFeignClient;
import com.ezeeinfo.controller.io.ProductIO;
import com.ezeeinfo.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	ProductFeignClient productFeignClient;

	@Override
	public List<ProductIO> getAllProducts(String namespaceCode) {
		return productFeignClient.getAllProducts(namespaceCode);
	}

	@Override
	public ProductIO update(String token, ProductIO productIO) {
		return productFeignClient.update(token, productIO);
	}

}
