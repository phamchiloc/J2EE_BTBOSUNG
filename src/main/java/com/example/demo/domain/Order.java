package com.example.demo.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    @Id
    private String id;

    @Field("customerName")
    private String customerName;

    @Field("customerEmail")
    private String customerEmail;

    @Field("customerPhone")
    private String customerPhone;

    @Field("address")
    private String address;

    @Field("totalAmount")
    private BigDecimal totalAmount;

    @Field("status")
    @Builder.Default
    private String status = "PENDING";

    @Field("createdAt")
    private LocalDateTime createdAt;

    @Field("orderDetails")
    @Builder.Default
    private List<OrderDetail> orderDetails = new ArrayList<>();
}
