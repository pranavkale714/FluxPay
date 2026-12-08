package com.PK.FluxPay.merchant.entity;

import com.PK.FluxPay.common.enums.BusinessType;
import com.PK.FluxPay.common.enums.MerchantStatus;
import jakarta.persistence.*;
import sun.jvm.hotspot.debugger.cdbg.EnumType;

import java.util.UUID;


@Entity
@Table(name = "merchant")
public class Merchant {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false,length = 100)
    private String name;

    @Column(unique = true,nullable = false)
    private String email;

    @Column(length = 20)
    private String contactNumber;

    @Column(length = 50)
    @Enumerated(EnumTypeype.String;
    private BusinessType businessType;

    @Column(length = 100)
    private String businessName;

    @Column(length = 200)
    private String websiteUrl;

    @Column(length = 200,nullable = false)
    private MerchantStatus merchantStatus;

    @Column(length = 20)
    private String gstId;

    @Column(length = 20)
    private String panId;

    @Column(length = 200)
    private String settlementBankAccount;

    @Column(length = 20)
    private String settlementBankIfsc;

    @Column(length = 200)
    private String settlementBankAccountHolderName;

}
