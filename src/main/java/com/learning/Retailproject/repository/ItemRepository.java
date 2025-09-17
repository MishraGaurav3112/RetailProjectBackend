package com.learning.Retailproject.repository;

import com.learning.Retailproject.entity.ItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ItemRepository extends JpaRepository<ItemEntity, Long> {

    Optional<ItemEntity> findByItemId(String id);

  // Integer countByCategoryId(Long id);
  // Corrected method
  Integer countByCategoryEntity_Id(Long categoryId);



    // In ItemRepository
  //  Integer countByCategory_Id(Long categoryId); // Use underscore to access nested property


}
