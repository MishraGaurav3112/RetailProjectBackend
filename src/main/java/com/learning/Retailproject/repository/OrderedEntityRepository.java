package com.learning.Retailproject.repository;

import com.learning.Retailproject.entity.OrderedEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface OrderedEntityRepository extends JpaRepository<OrderedEntity,Long> {

    Optional<OrderedEntity> findByOrderId(String orderId);


    List<OrderedEntity> findAllByOrderByCreatedAtDesc();

    void delete(OrderedEntity existingOrder);


    @Query("SELECT SUM(o.grandTotal) FROM OrderedEntity o WHERE DATE(o.createdAt) = :date")
    Double sumSalesByDate(@Param("date") LocalDate date);


    @Query("SELECT COUNT(o) FROM OrderedEntity o WHERE DATE(o.createdAt) = :date")
    Long countByOrderDate(@Param("date") LocalDate date );


//    @Query("SELECT o FROM OrderEntity o ORDER BY o.createdAt DESC")
//    List<OrderedEntity> findRecentOrders(Pageable pageable);

    @Query("SELECT o FROM OrderedEntity o ORDER BY o.createdAt DESC")
    List<OrderedEntity> findRecentOrders(Pageable pageable);



}
