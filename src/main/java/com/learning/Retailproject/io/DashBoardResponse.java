package com.learning.Retailproject.io;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DashBoardResponse {

    private Double todaySales;
    private Long todayOrderCount;
    private List<OrderedResponse> recentOrders;
}
