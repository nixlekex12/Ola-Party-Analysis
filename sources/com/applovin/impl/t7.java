package com.applovin.impl;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class t7 {
    private final String a;
    private final String b;
    private final Map c;
    private final long d;

    public t7(String r2, Map r3, Map r4) {
        this.a = UUID.randomUUID().toString();
        this.b = r2;
        HashMap r5 = new HashMap();
        this.c = r5;
        r5.putAll(r3);
        r5.put("applovin_sdk_super_properties", r4);
        this.d = System.currentTimeMillis();
    }

    public long a() {
        return this.d;
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.b;
    }

    public Map d() {
        return this.c;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L38:
        return false;
    L8:
        if (getClass() != r8.getClass()) goto L38;
        t7 r9 = (t7) r8;
        if (this.d == r9.d) goto L13;
        return false;
    L13:
        String r2 = this.b;
        if (r2 == null) goto L19;
        if (r2.equals(r9.b) == false) goto L20;
    L21:
        Map r3 = this.c;
        if (r3 == null) goto L27;
        if (r3.equals(r9.c) == false) goto L28;
    L29:
        String r4 = this.a;
        String r10 = r9.a;
        if (r4 != null) goto L32;
        if (r10 == null) goto L40;
    L36:
        return false;
    L40:
        return true;
    L32:
        if (r4.equals(r10) == false) goto L36;
        return true;
    L28:
        return false;
    L27:
        if (r9.c == null) goto L29;
    L20:
        return false;
    L19:
        if (r9.b == null) goto L21;
        goto L20
    }

    public int hashCode() {
        String r0 = this.b;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = r2 * 31;
        Map r4 = this.c;
        if (r4 == null) goto L9;
        int r5 = r4.hashCode();
    L10:
        int r6 = (r3 + r5) * 31;
        long r7 = this.d;
        int r8 = (r6 + ((int) (r7 ^ (r7 >>> 32)))) * 31;
        String r9 = this.a;
        if (r9 == null) goto L14;
        r1 = r9.hashCode();
    L14:
        return r8 + r1;
    L9:
        r5 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    public String toString() {
        return "Event{name='" + this.b + "', id='" + this.a + "', creationTimestampMillis=" + this.d + ", parameters=" + this.c + '}';
    }
}
