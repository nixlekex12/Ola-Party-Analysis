package com.yy.gslbsdk.device;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private int a;
    private int b;
    private String c;
    private com.yy.gslbsdk.control.b d;

    public b() {
        this.a = 1;
        this.d = com.yy.gslbsdk.control.b.c();
    }

    public int a() {
        return this.b;
    }

    public String b() {
        int r0 = this.a;     // Catch: Exception -> L16
        if (r0 == 0) goto L15;
        if (r0 == 1) goto L15;
        if (r0 != 2) goto L13;
        return String.valueOf(this.a) + "-" + this.c + "-" + com.yy.gslbsdk.util.c.d;
    L13:
        return String.valueOf(this.a) + "-" + this.b + "-" + com.yy.gslbsdk.util.c.d;
    L15:
        return String.valueOf(this.a) + "-" + com.yy.gslbsdk.util.c.d;
    L16:
        return "unknown";
    }

    public int c() {
        return this.a;
    }

    public com.yy.gslbsdk.control.b d() {
        return this.d;
    }

    public void e(int r1) {
        this.b = r1;
    }

    public void f(int r1) {
        this.a = r1;
    }

    public void g(com.yy.gslbsdk.control.b r1) {
        this.d = r1;
    }

    public void h(String r1) {
        this.c = r1;
    }
}
