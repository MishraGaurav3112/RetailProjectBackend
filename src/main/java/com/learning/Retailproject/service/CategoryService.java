package com.learning.Retailproject.service;

import com.learning.Retailproject.io.CategoryRequest;
import com.learning.Retailproject.io.CategoryResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;


public interface CategoryService {

   CategoryResponse addCategory(CategoryRequest request, MultipartFile file);

   List<CategoryResponse> getAllcategories();

   void delete(String categoryId);
}
