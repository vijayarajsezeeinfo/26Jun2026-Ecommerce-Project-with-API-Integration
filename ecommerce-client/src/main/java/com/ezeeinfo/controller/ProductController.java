package com.ezeeinfo.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.ezeeinfo.controller.io.ProductIO;
import com.ezeeinfo.service.ProductService;

@RestController
@RequestMapping("/feign/product")
public class ProductController {

	@Autowired
	ProductService productService;

	private static final Logger LOG = LoggerFactory.getLogger(ProductController.class);

	@RequestMapping(value = "/{namespaceCode}", method = RequestMethod.GET)
	public List<ProductIO> getAllProducts(@PathVariable("namespaceCode") String namespaceCode) {
		List<ProductIO> productIOs = productService.getAllProducts(namespaceCode);
		LOG.info("Products in namespace {} are {}", namespaceCode, productIOs);
		return productIOs;
	}

	@RequestMapping(value = "/", method = RequestMethod.POST)
	public ProductIO update(@RequestHeader("Authorization") String token, @RequestBody ProductIO productIO) {
		ProductIO productIO2 = productService.update(token, productIO);
		return productIO2;
	}

}
