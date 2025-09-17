package com.learning.Retailproject.service;

import com.learning.Retailproject.io.ItemRequest;
import com.learning.Retailproject.io.ItemResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ItemService {

   ItemResponse add(ItemRequest request, MultipartFile file);

   List<ItemResponse> fetchItems();

   void deleteItems(String itemId);

}
