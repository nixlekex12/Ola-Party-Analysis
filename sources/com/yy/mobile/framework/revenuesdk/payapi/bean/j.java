package com.yy.mobile.framework.revenuesdk.payapi.bean;

import com.yy.mobile.framework.revenuesdk.baseapi.RevenuePurchaseState;

/* JADX INFO: loaded from: classes10.dex */
public class j {
    public String a;
    public String b;
    public long c;
    public int d;
    public String e;
    public RevenuePurchaseState f;
    public String g;
    public final String h;

    public j(String r3) {
        this.a = "";
        this.b = "";
        this.e = "";
        this.f = RevenuePurchaseState.UNSPECIFIED_STATE;
        this.g = "";
        this.h = r3;
    }

    public String toString() {
        return "PurchaseStatusInfo{productId='" + this.a + "', orderId='" + this.b + "', uid=" + this.c + ", status=" + this.d + ", developerPayload='" + this.e + "', payStatus=" + this.f + ", gpOrderId='" + this.g + "', chorderid='" + this.h + "'}";
    }
}
