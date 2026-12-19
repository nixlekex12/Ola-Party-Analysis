package com.yy.mobile.framework.revenuesdk.payapi.callbackresult;

/* JADX INFO: loaded from: classes10.dex */
public class e {
    final int a;
    final String b;
    final String c;
    final String d;
    final String e;
    final String f;
    final String g;

    public e(int r1, String r2, String r3, String r4, String r5, String r6, String r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
        this.g = r7;
    }

    public String a() {
        return this.g;
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.b;
    }

    public String toString() {
        return "PayOrderResult{result=" + this.a + ", payUrl='" + this.b + "', payChannel='" + this.c + "', orderId='" + this.d + "', payMethod='" + this.e + "', expand='" + this.g + "'}";
    }
}
