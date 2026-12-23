package com.PK.FluxPay.payment;

import com.PK.FluxPay.common.entity.Money;
import com.PK.FluxPay.common.enums.OrderStatus;
import com.PK.FluxPay.common.enums.UserRole;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import javax.lang.model.element.Name;
import java.sql.Types;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "order_record")
public class OrderRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name ="merchant_id",nullable = false)
    private UUID merchantId;

    @Embedded
    private Money amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private OrderStatus orderStatus = OrderStatus.CREATED;

    @Column(nullable = false)
    private Integer attempts;

    @JdbcTypeCode((SqlTypes.JSON))
    @Column(columnDefinition = "json")
    private Map<String, Object> notes;

    @Column(name ="expires_at",nullable = false)
    private LocalDateTime expiresAt;




}
