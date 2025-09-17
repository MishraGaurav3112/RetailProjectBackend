package com.learning.Retailproject.service.impl;

import com.learning.Retailproject.entity.CategoryEntity;
import com.learning.Retailproject.entity.ItemEntity;
import com.learning.Retailproject.io.ItemRequest;
import com.learning.Retailproject.io.ItemResponse;
import com.learning.Retailproject.repository.CategoryRepository;
import com.learning.Retailproject.repository.ItemRepository;
import com.learning.Retailproject.service.FileUploadService;
import com.learning.Retailproject.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {
    
    private final FileUploadService fileUploadService;

    private final CategoryRepository categoryRepository;

    private final ItemRepository itemRepository;

    @Override
    public ItemResponse add(ItemRequest request, MultipartFile file) {
        String imgUrl = fileUploadService.uploadFile(file);
        ItemEntity newItem = convertToEntity(request);

        CategoryEntity existingCategory = categoryRepository.findByCategoryId(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not Found: " + request.getCategoryId()));
        newItem.setCategoryEntity(existingCategory);
        newItem.setImageUrl(imgUrl);

        newItem = itemRepository.save(newItem);

       return convertToresponse(newItem);


    }

    private ItemResponse convertToresponse(ItemEntity newItem) {
        return ItemResponse.builder()
                .itemId(newItem.getItemId())
                .name(newItem.getName())
                .description(newItem.getDescription())
                .price(newItem.getPrice())
                .imgUrl(newItem.getImageUrl())
                .categoryName(newItem.getCategoryEntity().getName())
                .categoryId(newItem.getCategoryEntity().getCategoryId())
                .createdAt(newItem.getCreatedAt())
                .updatedAt(newItem.getUpdatedAt())
                .build();


    }

    private ItemEntity convertToEntity(ItemRequest request) {
       return ItemEntity.builder()
                .itemId(UUID.randomUUID().toString())
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .build();
    }

    @Override
    public List<ItemResponse> fetchItems() {
      return   itemRepository.findAll()
                .stream()
                .map(itemEntity -> convertToresponse(itemEntity))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteItems(String itemId) {

        ItemEntity existinItem = itemRepository.findByItemId(itemId)
                .orElseThrow(() -> new RuntimeException("Item Not Found: " + itemId));

        boolean isFileDeleted = fileUploadService.deleteFile(existinItem.getImageUrl());

        if(isFileDeleted){
            itemRepository.delete(existinItem);
        }else {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,"Unable To delete a image File");
        }


    }
}
