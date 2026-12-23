package com.PK.FluxPay.payment.entity;

import com.PK.FluxPay.common.entity.Money;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "payment")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private OrderRecord order;

    @Column(name ="merchant_id",nullable = false)
    private UUID merchantId;

    private Money amount;

    private String idempotencyKey;

    private




}
