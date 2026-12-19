package com.yy.hiyo.wallet.base.pay.bean;

import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Keep
public final class OrderInfoRes {
    private final int bonusCurrencyAmount;

    @Nullable
    private final RechargeOrder chargeOrder;
    private final int offerCurrencyAmount;
    private final int offerType;
    private final double srcAmount;

    @NotNull
    private final String srcCurrencySymbol;

    public OrderInfoRes() {
        this.srcCurrencySymbol = "";
    }

    public final int getBonusCurrencyAmount() {
        return this.bonusCurrencyAmount;
    }

    @Nullable
    public final RechargeOrder getChargeOrder() {
        return this.chargeOrder;
    }

    public final int getOfferCurrencyAmount() {
        return this.offerCurrencyAmount;
    }

    public final int getOfferType() {
        return this.offerType;
    }

    public final double getSrcAmount() {
        return this.srcAmount;
    }

    @NotNull
    public final String getSrcCurrencySymbol() {
        return this.srcCurrencySymbol;
    }
}
