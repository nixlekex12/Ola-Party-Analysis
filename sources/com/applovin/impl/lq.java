package com.applovin.impl;

import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class lq {
    private String a;
    private String b;
    private String c;
    private long d;
    private int e;

    private lq() {
        this.d = -1;
        this.e = -1;
    }

    private static int a(String r1, fq r2) {
        if ("start".equalsIgnoreCase(r1) == false) goto L7;
        return 0;
    L7:
        if ("firstQuartile".equalsIgnoreCase(r1) == false) goto L11;
        return 25;
    L11:
        if ("midpoint".equalsIgnoreCase(r1) == false) goto L15;
        return 50;
    L15:
        if ("thirdQuartile".equalsIgnoreCase(r1) == false) goto L19;
        return 75;
    L19:
        if ("complete".equalsIgnoreCase(r1) == false) goto L24;
        if (r2 != null) goto L26;
        return 95;
    L26:
        return r2.g();
    L24:
        return -1;
    }

    public static lq a(fs r10, fq r11, com.applovin.impl.sdk.k r12) {
        if (r10 == null) goto L48;
        if (r12 == null) goto L46;
        String r2 = r10.d();     // Catch: Throwable -> L38
        if (StringUtils.isValidString(r2) == false) goto L34;
        lq r3 = new lq();     // Catch: Throwable -> L38
        r3.c = r2;     // Catch: Throwable -> L38
        r3.a = (String) r10.a().get("id");     // Catch: Throwable -> L38
        r3.b = (String) r10.a().get("event");     // Catch: Throwable -> L38
        r3.e = a(r3.a(), r11);     // Catch: Throwable -> L38
        String r13 = (String) r10.a().get("offset");     // Catch: Throwable -> L38
        if (StringUtils.isValidString(r13) == false) goto L33;
        String r14 = r13.trim();     // Catch: Throwable -> L38
        if (r14.contains("%") == false) goto L13;
        r3.e = StringUtils.parseInt(r14.substring(0, r14.length() - 1));     // Catch: Throwable -> L38
        goto L33
    L13:
        if (r14.contains(":") == false) goto L33;
        List<String> r15 = CollectionUtils.explode(r14, ":");     // Catch: Throwable -> L38
        int r16 = r15.size();     // Catch: Throwable -> L38
        if (r16 <= 0) goto L33;
        long r4 = 0;
        int r0 = r16 - 1;     // Catch: Throwable -> L38
        int r5 = r0;
    L17:
        if (r5 < 0) goto L32;
        String r6 = r15.get(r5);     // Catch: Throwable -> L38
        if (StringUtils.isNumeric(r6) == false) goto L31;
        int r7 = Integer.parseInt(r6);     // Catch: Throwable -> L38
        if (r5 != r0) goto L25;
        long r8 = r7;
    L23:
        r4 = r4 + r8;     // Catch: Throwable -> L38
        goto L31
    L25:
        if (r5 != (r16 - 2)) goto L29;
        TimeUnit r9 = TimeUnit.MINUTES;     // Catch: Throwable -> L38
        long r17 = r7;
    L27:
        r8 = r9.toSeconds(r17);     // Catch: Throwable -> L38
        goto L23
    L29:
        if (r5 != (r16 - 3)) goto L31;
        r9 = TimeUnit.HOURS;     // Catch: Throwable -> L38
        r17 = r7;
    L31:
        r5 = r5 - 1;     // Catch: Throwable -> L38
        goto L17
    L32:
        r3.d = r4;     // Catch: Throwable -> L38
        r3.e = -1;     // Catch: Throwable -> L38
    L33:
        return r3;
    L34:
        r12.L();     // Catch: Throwable -> L38
        if (com.applovin.impl.sdk.t.a() == false) goto L54;
        r12.L().b("VastTracker", "Unable to create tracker. Could not find URL.");     // Catch: Throwable -> L38
        return null;
    L54:
        return null;
    L38:
        th = move-exception;
        r12.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L42;
        r12.L().a("VastTracker", "Error occurred while initializing", th);
    L42:
        r12.B().a("VastTracker", th);
        return null;
    L46:
        throw new IllegalArgumentException("No sdk specified.");
    L48:
        throw new IllegalArgumentException("No node specified.");
    }

    public String a() {
        return this.b;
    }

    public boolean a(long r8, int r10) {
        long r0 = this.d;
        if (r0 < 0) goto L5;
        boolean r4 = true;
    L7:
        if (r8 < r0) goto L9;
        boolean r9 = true;
    L10:
        int r11 = this.e;
        if (r11 < 0) goto L13;
        boolean r1 = true;
    L14:
        if (r10 < r11) goto L16;
        boolean r12 = true;
    L17:
        if (r4 == false) goto L19;
        if (r9 == false) goto L19;
        return true;
    L19:
        if (r1 == false) goto L22;
        if (r12 == false) goto L22;
        return true;
    L22:
        return false;
    L16:
        r12 = false;
        goto L17
    L13:
        r1 = false;
        goto L14
    L9:
        r9 = false;
        goto L10
    L5:
        r4 = false;
        goto L7
    }

    public String b() {
        return this.c;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if ((r7 instanceof lq) == true) goto L8;
        return false;
    L8:
        lq r8 = (lq) r7;
        if (this.d == r8.d) goto L12;
        return false;
    L12:
        if (this.e == r8.e) goto L14;
        return false;
    L14:
        String r0 = this.a;
        if (r0 == null) goto L20;
        if (r0.equals(r8.a) == false) goto L21;
    L22:
        String r1 = this.b;
        if (r1 == null) goto L28;
        if (r1.equals(r8.b) == true) goto L31;
    L29:
        return false;
    L31:
        return this.c.equals(r8.c);
    L28:
        if (r8.b == null) goto L31;
    L21:
        return false;
    L20:
        if (r8.a == null) goto L22;
        goto L21
    }

    public int hashCode() {
        String r0 = this.a;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = r2 * 31;
        String r4 = this.b;
        if (r4 == null) goto L9;
        r1 = r4.hashCode();
    L9:
        int r5 = (((r3 + r1) * 31) + this.c.hashCode()) * 31;
        long r6 = this.d;
        return ((r5 + ((int) (r6 ^ (r6 >>> 32)))) * 31) + this.e;
    L5:
        r2 = 0;
        goto L6
    }

    public String toString() {
        return "VastTracker{identifier='" + this.a + "', event='" + this.b + "', uriString='" + this.c + "', offsetSeconds=" + this.d + ", offsetPercent=" + this.e + '}';
    }
}
