package com.yy.hiyo.wallet.base.pay.bean;

import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Keep
public final class RechargeOrder {

    @NotNull
    private final String actionId;
    private final double amount;
    private final int appid;

    @NotNull
    private final String bankId;
    private final long chDealTime;

    @NotNull
    private final String chOrderId;
    private final int channelType;
    private final int chargeConfigId;
    private final long createTime;
    private final int currencyType;

    @NotNull
    private final String expand;

    @NotNull
    private final String externOrderId;
    private final long finishTime;
    private final long id;

    @NotNull
    private final String payChannel;

    @NotNull
    private final String payMethod;

    @NotNull
    private final String prodDesc;

    @NotNull
    private final String prodId;

    @NotNull
    private final String prodName;

    @NotNull
    private final String productId;

    @NotNull
    private final String sid;
    private final int status;
    private final long uid;

    @NotNull
    private final String userIp;

    public RechargeOrder() {
        this.sid = "";
        this.status = OrderStatus.LOCAL.getCode();
        this.payChannel = "";
        this.payMethod = "";
        this.bankId = "";
        this.prodId = "";
        this.prodName = "";
        this.prodDesc = "";
        this.userIp = "";
        this.externOrderId = "";
        this.chOrderId = "";
        this.expand = "";
        this.actionId = "";
        this.productId = "";
    }

    @NotNull
    public final String getActionId() {
        return this.actionId;
    }

    public final double getAmount() {
        return this.amount;
    }

    public final int getAppid() {
        return this.appid;
    }

    @NotNull
    public final String getBankId() {
        return this.bankId;
    }

    public final long getChDealTime() {
        return this.chDealTime;
    }

    @NotNull
    public final String getChOrderId() {
        return this.chOrderId;
    }

    public final int getChannelType() {
        return this.channelType;
    }

    public final int getChargeConfigId() {
        return this.chargeConfigId;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final int getCurrencyType() {
        return this.currencyType;
    }

    @NotNull
    public final String getExpand() {
        return this.expand;
    }

    @NotNull
    public final String getExternOrderId() {
        return this.externOrderId;
    }

    public final long getFinishTime() {
        return this.finishTime;
    }

    public final long getId() {
        return this.id;
    }

    @NotNull
    public final String getPayChannel() {
        return this.payChannel;
    }

    @NotNull
    public final String getPayMethod() {
        return this.payMethod;
    }

    @NotNull
    public final String getProdDesc() {
        return this.prodDesc;
    }

    @NotNull
    public final String getProdId() {
        return this.prodId;
    }

    @NotNull
    public final String getProdName() {
        return this.prodName;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final String getSid() {
        return this.sid;
    }

    public final int getStatus() {
        return this.status;
    }

    public final long getUid() {
        return this.uid;
    }

    @NotNull
    public final String getUserIp() {
        return this.userIp;
    }
}
