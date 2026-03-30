package com.example.demo.domain;

import org.springframework.data.mongodb.core.mapping.Field;
import lombok.*;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderDetail {

    @Field("productId")
    private String productId;

    @Field("productName")
    private String productName;

    @Field("quantity")
    private Integer quantity;

    @Field("unitPrice")
    private BigDecimal unitPrice;

    @Field("subtotal")
    private BigDecimal subtotal;
}
