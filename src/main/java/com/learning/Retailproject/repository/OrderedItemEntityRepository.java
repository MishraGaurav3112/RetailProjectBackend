package com.learning.Retailproject.repository;

import com.learning.Retailproject.entity.OrderedItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderedItemEntityRepository extends JpaRepository<OrderedItemEntity, Long> {

}
