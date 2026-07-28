package com.klef.soa.service;

import com.klef.soa.dto.ProductDTO;
import java.util.List;

public interface APIService {
	
	List<ProductDTO> displayAllProducts();
	ProductDTO displayById(int id);
}
