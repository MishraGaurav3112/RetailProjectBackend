package com.learning.Retailproject.service.impl;

import com.learning.Retailproject.entity.CategoryEntity;
import com.learning.Retailproject.io.CategoryRequest;
import com.learning.Retailproject.io.CategoryResponse;
import com.learning.Retailproject.repository.CategoryRepository;
import com.learning.Retailproject.repository.ItemRepository;
import com.learning.Retailproject.service.CategoryService;
import com.learning.Retailproject.service.FileUploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    private final FileUploadService fileUploadService;
    
    private final ItemRepository itemRepository;

    @Override
    public CategoryResponse addCategory(CategoryRequest request, MultipartFile file) {
        String imgUrl = fileUploadService.uploadFile(file);
       CategoryEntity newCtegory =  convertToEntity(request);
       newCtegory.setImgUrl(imgUrl);
        newCtegory = categoryRepository.save(newCtegory);

        return  convertToResponse(newCtegory);

    }

    @Override
    public List<CategoryResponse> getAllcategories() {
      return categoryRepository.findAll()
               .stream()
               .map(categoryEntity -> convertToResponse(categoryEntity))
               .collect(Collectors.toList());
    }

    @Override
    public void delete(String categoryId) {
        CategoryEntity existingcategory = categoryRepository.findByCategoryId(categoryId)
                .orElseThrow(() -> new RuntimeException("Category Not Found: " + categoryId));

        fileUploadService.deleteFile(existingcategory.getImgUrl());
        categoryRepository.delete(existingcategory);
    }

    private CategoryResponse convertToResponse(CategoryEntity newCategoryDb) {
        Integer itemCount = itemRepository.countByCategoryEntity_Id(newCategoryDb.getId());
        return CategoryResponse.builder()
                .categoryId(newCategoryDb.getCategoryId())
                .name(newCategoryDb.getName())
                .description(newCategoryDb.getDescription())
                .bgColor(newCategoryDb.getBgColor())
                .imgUrl(newCategoryDb.getImgUrl())
                .createdAt(newCategoryDb.getCreatedAt())
                .updatedAt(newCategoryDb.getUpdatedAt())
                .items(itemCount)
                .build();

    }

    private CategoryEntity convertToEntity(CategoryRequest request) {
       return CategoryEntity.builder()
                .categoryId(UUID.randomUUID().toString())
                .name(request.getName())
                .description(request.getDescription())
                .bgColor(request.getBgColor())
                .build();
    }
}
