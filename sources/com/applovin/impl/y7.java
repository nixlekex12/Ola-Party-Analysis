package com.applovin.impl;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class y7 extends kh {
    public static final m2.a l = null;
    public final int d;
    public final String f;
    public final int g;
    public final d9 h;
    public final int i;
    public final td j;
    final boolean k;

    static {
        l = new ya0();
    }

    private y7(int r11, Throwable r12, int r13) {
        this(r11, r12, null, r13, null, -1, null, 4, false);
    }

    private y7(int r15, Throwable r16, String r17, int r18, String r19, int r20, d9 r21, int r22, boolean r23) {
        this(a(r15, r17, r19, r20, r21, r22), r16, r18, r15, r19, r20, r21, r22, null, SystemClock.elapsedRealtime(), r23);
    }

    private y7(Bundle r3) {
        super(r3);
        this.d = r3.getInt(kh.b(1001), 2);
        this.f = r3.getString(kh.b(1002));
        this.g = r3.getInt(kh.b(1003), -1);
        this.h = (d9) n2.a(d9.I, r3.getBundle(kh.b(1004)));
        this.i = r3.getInt(kh.b(1005), 4);
        this.k = r3.getBoolean(kh.b(1006), false);
        this.j = null;
    }

    private y7(String r10, Throwable r11, int r12, int r13, String r14, int r15, d9 r16, int r17, td r18, long r19, boolean r21) {
        super(r10, r11, r12, r19);
        boolean r0 = false;
        if (r21 == false) goto L7;
        if (r13 == 1) goto L7;
        boolean r2 = false;
    L8:
        a1.a(r2);
        if (r11 == null) goto L11;
    L12:
        r0 = true;
    L13:
        a1.a(r0);
        this.d = r13;
        this.f = r14;
        this.g = r15;
        this.h = r16;
        this.i = r17;
        this.j = r18;
        this.k = r21;
        return;
    L11:
        if (r13 != 3) goto L13;
    L7:
        r2 = true;
        goto L8
    }

    public static y7 a(IOException r2, int r3) {
        return new y7(0, r2, r3);
    }

    public static y7 a(RuntimeException r1) {
        return a(r1, 1000);
    }

    public static y7 a(RuntimeException r2, int r3) {
        return new y7(2, r2, r3);
    }

    public static y7 a(Throwable r11, String r12, int r13, d9 r14, int r15, boolean r16, int r17) {
        if (r14 != null) goto L5;
        int r8 = 4;
    L7:
        return new y7(1, r11, null, r17, r12, r13, r14, r8, r16);
    L5:
        r8 = r15;
        goto L7
    }

    private static String a(int r1, String r2, String r3, int r4, d9 r5, int r6) {
        if (r1 != 0) goto L4;
        String r7 = "Source error";
    L12:
        if (TextUtils.isEmpty(r2) == false) goto L14;
        return r7;
    L14:
        return r7 + ": " + r2;
    L4:
        if (r1 != 1) goto L6;
        r7 = r3 + " error, index=" + r4 + ", format=" + r5 + ", format_supported=" + r2.b(r6);
        goto L12
    L6:
        if (r1 == 3) goto L8;
        r7 = "Unexpected runtime error";
        goto L12
    L8:
        r7 = "Remote error";
        goto L12
    }

    public static /* synthetic */ y7 c(Bundle r1) {
        return new y7(r1);
    }

    y7 a(td r15) {
        return new y7((String) yp.a(getMessage()), getCause(), this.a, this.d, this.f, this.g, this.h, this.i, r15, this.b, this.k);
    }
}
