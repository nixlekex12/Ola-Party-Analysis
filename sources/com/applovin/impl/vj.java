package com.applovin.impl;

import com.applovin.mediation.MaxError;

/* JADX INFO: loaded from: classes.dex */
public class vj {
    private final wj a;
    private final String b;
    private final String c;
    private final String d;
    private final MaxError e;
    private final long f;
    private final long g;
    private final boolean h;

    public interface a {
        void a(vj r1);
    }

    private vj(wj r14, com.applovin.impl.mediation.g r15, String r16, MaxError r17, long r18, long r20) {
        String r0 = null;
        if (r15 == null) goto L5;
        String r10 = r15.i();
    L6:
        if (r15 == null) goto L8;
        r0 = r15.b();
    L8:
        this(r14, r16, r17, r18, r20, r10, r0, false);
        return;
    L5:
        r10 = null;
        goto L6
    }

    private vj(wj r1, String r2, MaxError r3, long r4, long r6, String r8, String r9, boolean r10) {
        this.a = r1;
        this.d = r2;
        this.e = r3;
        this.f = r4;
        this.g = r6;
        this.b = r8;
        this.c = r9;
        this.h = r10;
    }

    public static vj a(vj r12) {
        return new vj(r12.f(), r12.e(), r12.c(), r12.f, r12.g, r12.d(), r12.a(), true);
    }

    public static vj a(wj r10, com.applovin.impl.mediation.g r11, MaxError r12, long r13, long r15) {
        if (r10 == null) goto L6;
        return new vj(r10, r11, null, r12, r13, r15);
    L6:
        throw new IllegalArgumentException("No spec specified");
    }

    public static vj a(wj r10, com.applovin.impl.mediation.g r11, String r12, long r13, long r15) {
        if (r10 == null) goto L9;
        if (r11 == null) goto L7;
        return new vj(r10, r11, r12, null, r13, r15);
    L7:
        throw new IllegalArgumentException("No adapterWrapper specified");
    L9:
        throw new IllegalArgumentException("No spec specified");
    }

    public static vj a(wj r7, MaxError r8) {
        return a(r7, null, r8, -1, -1);
    }

    public String a() {
        return this.c;
    }

    public long b() {
        return this.g;
    }

    public MaxError c() {
        return this.e;
    }

    public String d() {
        return this.b;
    }

    public String e() {
        return this.d;
    }

    public wj f() {
        return this.a;
    }

    public boolean g() {
        return this.h;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("SignalCollectionResult{mSignalProviderSpec=");
        r0.append(this.a);
        r0.append(", mSdkVersion='");
        r0.append(this.b);
        r0.append('\'');
        r0.append(", mAdapterVersion='");
        r0.append(this.c);
        r0.append('\'');
        r0.append(", mSignalDataLength='");
        String r2 = this.d;
        if (r2 == null) goto L5;
        int r3 = r2.length();
    L6:
        r0.append(r3);
        r0.append('\'');
        r0.append(", mErrorMessage=");
        MaxError r1 = this.e;
        if (r1 == null) goto L9;
        String r4 = r1.getMessage();
    L10:
        r0.append(r4);
        r0.append('}');
        return r0.toString();
    L9:
        r4 = "";
        goto L10
    L5:
        r3 = 0;
        goto L6
    }
}
