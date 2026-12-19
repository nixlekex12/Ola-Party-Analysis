package com.applovin.impl;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j5 {
    public final Uri a;
    public final long b;
    public final int c;
    public final byte[] d;
    public final Map e;
    public final long f;
    public final long g;
    public final long h;
    public final String i;
    public final int j;
    public final Object k;

    static /* synthetic */ class a {
    }

    public static final class b {
        private Uri a;
        private long b;
        private int c;
        private byte[] d;
        private Map e;
        private long f;
        private long g;
        private String h;
        private int i;
        private Object j;

        public b() {
            this.c = 1;
            this.e = Collections.emptyMap();
            this.g = -1;
        }

        private b(j5 r3) {
            this.a = r3.a;
            this.b = r3.b;
            this.c = r3.c;
            this.d = r3.d;
            this.e = r3.e;
            this.f = r3.g;
            this.g = r3.h;
            this.h = r3.i;
            this.i = r3.j;
            this.j = r3.k;
        }

        /* synthetic */ b(j5 r1, a r2) {
            this(r1);
        }

        public b a(int r1) {
            this.i = r1;
            return this;
        }

        public b a(long r1) {
            this.f = r1;
            return this;
        }

        public b a(Uri r1) {
            this.a = r1;
            return this;
        }

        public b a(String r1) {
            this.h = r1;
            return this;
        }

        public b a(Map r1) {
            this.e = r1;
            return this;
        }

        public b a(byte[] r1) {
            this.d = r1;
            return this;
        }

        public j5 a() {
            a1.a(this.a, "The uri must be set.");
            return new j5(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, null);
        }

        public b b(int r1) {
            this.c = r1;
            return this;
        }

        public b b(String r1) {
            this.a = Uri.parse(r1);
            return this;
        }
    }

    private j5(Uri r16, long r17, int r19, byte[] r20, Map r21, long r22, long r24, String r26, int r27, Object r28) {
        byte[] r3 = r20;
        long r8 = r17 + r22;
        boolean r10 = true;
        if (r8 < 0) goto L5;
        boolean r14 = true;
    L6:
        a1.a(r14);
        if (r22 < 0) goto L9;
        boolean r15 = true;
    L10:
        a1.a(r15);
        if (r24 <= 0) goto L13;
    L16:
        a1.a(r10);
        this.a = r16;
        this.b = r17;
        this.c = r19;
        if (r3 != null) goto L19;
    L21:
        r3 = null;
    L22:
        this.d = r3;
        this.e = Collections.unmodifiableMap(new HashMap(r21));
        this.g = r22;
        this.f = r8;
        this.h = r24;
        this.i = r26;
        this.j = r27;
        this.k = r28;
        return;
    L19:
        if (r3.length == 0) goto L21;
    L13:
        if (r24 == (-1)) goto L16;
        r10 = false;
        goto L16
    L9:
        r15 = false;
        goto L10
    L5:
        r14 = false;
        goto L6
    }

    /* synthetic */ j5(Uri r1, long r2, int r4, byte[] r5, Map r6, long r7, long r9, String r11, int r12, Object r13, a r14) {
        this(r1, r2, r4, r5, r6, r7, r9, r11, r12, r13);
    }

    public static String a(int r1) {
        if (r1 != 1) goto L5;
        return "GET";
    L5:
        if (r1 != 2) goto L7;
        return "POST";
    L7:
        if (r1 != 3) goto L11;
        return "HEAD";
    L11:
        throw new IllegalStateException();
    }

    public b a() {
        return new b(this, null);
    }

    public final String b() {
        return a(this.c);
    }

    public boolean b(int r2) {
        if ((this.j & r2) != r2) goto L5;
        return true;
    L5:
        return false;
    }

    public String toString() {
        return "DataSpec[" + b() + " " + this.a + ", " + this.g + ", " + this.h + ", " + this.i + ", " + this.j + "]";
    }
}
