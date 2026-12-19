package com.applovin.impl;

import android.media.AudioAttributes;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class k1 implements m2 {
    public static final k1 g = null;
    public static final m2.a h = null;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    private AudioAttributes f;

    static /* synthetic */ class a {
    }

    public static final class b {
        private int a;
        private int b;
        private int c;
        private int d;

        public b() {
            this.a = 0;
            this.b = 0;
            this.c = 1;
            this.d = 1;
        }

        public b a(int r1) {
            this.d = r1;
            return this;
        }

        public k1 a() {
            return new k1(this.a, this.b, this.c, this.d, null);
        }

        public b b(int r1) {
            this.a = r1;
            return this;
        }

        public b c(int r1) {
            this.b = r1;
            return this;
        }

        public b d(int r1) {
            this.c = r1;
            return this;
        }
    }

    static {
        g = new b().a();
        h = new bz();
    }

    private k1(int r1, int r2, int r3, int r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    /* synthetic */ k1(int r1, int r2, int r3, int r4, a r5) {
        this(r1, r2, r3, r4);
    }

    private static /* synthetic */ k1 a(Bundle r3) {
        b r0 = new b();
        if (r3.containsKey(a(0)) == false) goto L6;
        r0.b(r3.getInt(a(0)));
    L6:
        if (r3.containsKey(a(1)) == false) goto L9;
        r0.c(r3.getInt(a(1)));
    L9:
        if (r3.containsKey(a(2)) == false) goto L12;
        r0.d(r3.getInt(a(2)));
    L12:
        if (r3.containsKey(a(3)) == false) goto L15;
        r0.a(r3.getInt(a(3)));
    L15:
        return r0.a();
    }

    private static String a(int r1) {
        return Integer.toString(r1, 36);
    }

    public static /* synthetic */ k1 b(Bundle r0) {
        return a(r0);
    }

    public AudioAttributes a() {
        if (this.f != null) goto L9;
        AudioAttributes.Builder r0 = new AudioAttributes.Builder().setContentType(this.a).setFlags(this.b).setUsage(this.c);
        if (yp.a < 29) goto L7;
        az.a(r0, this.d);
    L7:
        this.f = r0.build();
    L9:
        return this.f;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L21:
        return false;
    L8:
        if (k1.class != r5.getClass()) goto L21;
        k1 r6 = (k1) r5;
        if (this.a == r6.a) goto L13;
    L19:
        return false;
    L13:
        if (this.b != r6.b) goto L19;
        if (this.c != r6.c) goto L19;
        if (this.d != r6.d) goto L19;
        return true;
    }

    public int hashCode() {
        return ((((((this.a + 527) * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }
}
