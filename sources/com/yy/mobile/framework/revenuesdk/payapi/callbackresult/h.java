package com.yy.mobile.framework.revenuesdk.payapi.callbackresult;

/* JADX INFO: loaded from: classes10.dex */
public class h {
    private final String a;
    private final String b;
    private final String c;

    public h(String r1, String r2, String r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public String toString() {
        return "ReportPurchaseResult{purchaseData=" + this.a + ", purchaseSign='" + this.b + "', orderId='" + this.c + "'}";
    }
}
