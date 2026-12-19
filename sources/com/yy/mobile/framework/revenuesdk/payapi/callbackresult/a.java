package com.yy.mobile.framework.revenuesdk.payapi.callbackresult;

import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private final int a;
    private final List<com.yy.mobile.framework.revenuesdk.payapi.bean.d> b;

    public a(int r1, List<com.yy.mobile.framework.revenuesdk.payapi.bean.d> r2) {
        this.a = r1;
        this.b = r2;
    }

    public String toString() {
        return "CouponDiscountResult{userCouponId=" + this.a + ", discountList=" + this.b + '}';
    }
}
