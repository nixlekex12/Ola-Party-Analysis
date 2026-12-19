package com.xiaomi.push;

import java.net.InetSocketAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class ai {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f86a;

    public ai(String r1, int r2) {
        this.f86a = r1;
        this.a = r2;
    }

    public static ai a(String r2, int r3) {
        int r0 = r2.lastIndexOf(":");
        if (r0 == (-1)) goto L11;
        String r1 = r2.substring(0, r0);
        int r4 = Integer.parseInt(r2.substring(r0 + 1));     // Catch: NumberFormatException -> L12
        if (r4 <= 0) goto L9;
        r3 = r4;
    L9:
        r2 = r1;
    L11:
        return new ai(r2, r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static InetSocketAddress m258a(String r1, int r2) {
        ai r3 = a(r1, r2);
        return new InetSocketAddress(r3.m259a(), r3.a());
    }

    public int a() {
        return this.a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m259a() {
        return this.f86a;
    }

    public String toString() {
        if (this.a <= 0) goto L7;
        return this.f86a + ":" + this.a;
    L7:
        return this.f86a;
    }
}
