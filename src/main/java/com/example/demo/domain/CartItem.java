package com.example.demo.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Document(collection = "cart_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItem {

    @Id
    private String id;

    @Field("sessionId")
    private String sessionId;

    @Field("productId")
    private String productId;

    @Field("quantity")
    private Integer quantity;

    @Field("addedAt")
    private LocalDateTime addedAt;

    @Transient
    private String productName;

    @Transient
    private BigDecimal productPrice;
}
