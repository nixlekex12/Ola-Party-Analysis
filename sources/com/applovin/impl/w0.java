package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public class w0 {
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final int f;
    private final boolean g;

    public w0(String r2) {
        this(r2, -1);
    }

    public w0(String r6, int r7) {
        this.e = r6;
        this.f = r7;
        String[] r8 = r6.split(",");
        if (r8.length != 3) goto L5;
    L8:
        boolean r9 = true;
    L9:
        this.g = r9;
        String r4 = "";
        if (r9 == false) goto L14;
        this.a = a(r8[0]);
        this.b = a(r8[1]);
        this.c = a(r8[2]);
        if (r8.length != 4) goto L15;
        r4 = a(r8[3]);
    L15:
        this.d = r4;
        return;
    L14:
        this.a = "";
        this.b = "";
        this.c = "";
        goto L15
    L5:
        if (r8.length == 4) goto L8;
        r9 = false;
        goto L9
    }

    private String a(String r3) {
        return r3.replace(173, ' ').trim();
    }

    public String a() {
        return this.d;
    }

    protected boolean a(Object r1) {
        return r1 instanceof w0;
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.b;
    }

    public String d() {
        return this.e;
    }

    public String e() {
        return this.c;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof w0) == true) goto L8;
        return false;
    L8:
        w0 r6 = (w0) r5;
        if (r6.a(this) == true) goto L11;
        return false;
    L11:
        String r1 = b();
        String r3 = r6.b();
        if (r1 != null) goto L16;
        if (r3 != null) goto L17;
    L18:
        String r2 = c();
        String r4 = r6.c();
        if (r2 != null) goto L23;
        if (r4 != null) goto L24;
    L25:
        String r7 = e();
        String r8 = r6.e();
        if (r7 != null) goto L30;
        if (r8 != null) goto L31;
    L32:
        String r9 = a();
        String r10 = r6.a();
        if (r9 != null) goto L37;
        if (r10 != null) goto L38;
    L39:
        return true;
    L38:
        return false;
    L37:
        if (r9.equals(r10) == true) goto L39;
    L31:
        return false;
    L30:
        if (r7.equals(r8) == true) goto L32;
    L24:
        return false;
    L23:
        if (r2.equals(r4) == true) goto L25;
    L17:
        return false;
    L16:
        if (r1.equals(r3) == true) goto L18;
        goto L17
    }

    public int f() {
        return this.f;
    }

    public boolean g() {
        return this.a.equals("applovin.com");
    }

    public boolean h() {
        return this.g;
    }

    public int hashCode() {
        String r0 = b();
        int r1 = 43;
        if (r0 != null) goto L5;
        int r2 = 43;
    L6:
        String r3 = c();
        int r4 = (r2 + 59) * 59;
        if (r3 != null) goto L9;
        int r5 = 43;
    L10:
        int r6 = r4 + r5;
        String r7 = e();
        int r8 = r6 * 59;
        if (r7 != null) goto L13;
        int r9 = 43;
    L14:
        int r10 = r8 + r9;
        String r11 = a();
        int r12 = r10 * 59;
        if (r11 == null) goto L19;
        r1 = r11.hashCode();
    L19:
        return r12 + r1;
    L13:
        r9 = r7.hashCode();
        goto L14
    L9:
        r5 = r3.hashCode();
        goto L10
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    public String toString() {
        return "AppAdsTxtEntry(domainName=" + b() + ", publisherId=" + c() + ", relationship=" + e() + ", certificateAuthorityId=" + a() + ", rawValue=" + d() + ", rowNumber=" + f() + ", valid=" + h() + ")";
    }
}
