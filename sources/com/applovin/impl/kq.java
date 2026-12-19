package com.applovin.impl;

import com.applovin.impl.sdk.utils.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public class kq {
    private String a;
    private String b;

    private kq() {
    }

    public static kq a(fs r2, kq r3, com.applovin.impl.sdk.k r4) {
        if (r2 == null) goto L27;
        if (r4 == null) goto L25;
        if (r3 != null) goto L8;
        r3 = new kq();     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        r4.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L22;
        r4.L().a("VastSystemInfo", "Error occurred while initializing", th);
    L22:
        r4.B().a("VastSystemInfo", th);
        return null;
    L8:
        if (StringUtils.isValidString(r3.a) == true) goto L13;
        String r0 = r2.d();     // Catch: Throwable -> L18
        if (StringUtils.isValidString(r0) == false) goto L13;
        r3.a = r0;     // Catch: Throwable -> L18
    L13:
        if (StringUtils.isValidString(r3.b) == true) goto L17;
        String r5 = (String) r2.a().get("version");     // Catch: Throwable -> L18
        if (StringUtils.isValidString(r5) == false) goto L17;
        r3.b = r5;     // Catch: Throwable -> L18
    L17:
        return r3;
    L25:
        throw new IllegalArgumentException("No sdk specified.");
    L27:
        throw new IllegalArgumentException("No node specified.");
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof kq) == true) goto L8;
        return false;
    L8:
        kq r6 = (kq) r5;
        String r1 = this.a;
        if (r1 == null) goto L14;
        if (r1.equals(r6.a) == false) goto L15;
    L16:
        String r2 = this.b;
        String r7 = r6.b;
        if (r2 != null) goto L23;
        if (r7 == null) goto L24;
        return false;
    L24:
        return true;
    L23:
        return r2.equals(r7);
    L15:
        return false;
    L14:
        if (r6.a == null) goto L16;
        goto L15
    }

    public int hashCode() {
        String r0 = this.a;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = r2 * 31;
        String r4 = this.b;
        if (r4 == null) goto L10;
        r1 = r4.hashCode();
    L10:
        return r3 + r1;
    L5:
        r2 = 0;
        goto L6
    }

    public String toString() {
        return "VastSystemInfo{name='" + this.a + "', version='" + this.b + "'}";
    }
}
