package com.yy.hiyo.wallet.base.revenue.gift.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;

/* JADX INFO: loaded from: classes9.dex */
public final class GiftDynamicExpandInfo extends com.yy.base.event.kvo.e {

    @KvoFieldAnnotation(name = "kvo_gift_dynamic_corner_expiry_time")
    private long cornerExpiryTime;

    public GiftDynamicExpandInfo() {
        this.cornerExpiryTime = -1;
    }

    public final long getCornerExpiryTime() {
        return this.cornerExpiryTime;
    }

    public final void setCornerExpiryTime(long r1) {
        setValue("kvo_gift_dynamic_corner_expiry_time", Long.valueOf(r1));
    }
}
