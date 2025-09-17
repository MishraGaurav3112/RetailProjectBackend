package com.learning.Retailproject.contoller;


import com.learning.Retailproject.io.DashBoardResponse;
import com.learning.Retailproject.io.OrderedResponse;
import com.learning.Retailproject.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashBoardController {

    private final OrderService orderService;

    @GetMapping
    public DashBoardResponse getDashBoardData(){
        LocalDate today = LocalDate.now();

        Double todaySale = orderService.sumSalesByDate(today);

        Long todayOrderCount = orderService.countByOrderDate(today);

        List<OrderedResponse> recentOrders = orderService.findRecentOrders();

        return new DashBoardResponse(
                todaySale != null? todaySale:0.0,
                todayOrderCount != null ? todayOrderCount: 0,
                recentOrders

        );
    }

}
