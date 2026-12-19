package com.applovin.impl;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class z4 implements m2 {
    public static final z4 s = null;
    public static final m2.a t = null;
    public final CharSequence a;
    public final Layout.Alignment b;
    public final Layout.Alignment c;
    public final Bitmap d;
    public final float f;
    public final int g;
    public final int h;
    public final float i;
    public final int j;
    public final float k;
    public final float l;
    public final boolean m;
    public final int n;
    public final int o;
    public final float p;
    public final int q;
    public final float r;

    static /* synthetic */ class a {
    }

    public static final class b {
        private CharSequence a;
        private Bitmap b;
        private Layout.Alignment c;
        private Layout.Alignment d;
        private float e;
        private int f;
        private int g;
        private float h;
        private int i;
        private int j;
        private float k;
        private float l;
        private float m;
        private boolean n;
        private int o;
        private int p;
        private float q;

        public b() {
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = -3.4028235E38f;
            this.f = Integer.MIN_VALUE;
            this.g = Integer.MIN_VALUE;
            this.h = -3.4028235E38f;
            this.i = Integer.MIN_VALUE;
            this.j = Integer.MIN_VALUE;
            this.k = -3.4028235E38f;
            this.l = -3.4028235E38f;
            this.m = -3.4028235E38f;
            this.n = false;
            this.o = -16777216;
            this.p = Integer.MIN_VALUE;
        }

        private b(z4 r2) {
            this.a = r2.a;
            this.b = r2.d;
            this.c = r2.b;
            this.d = r2.c;
            this.e = r2.f;
            this.f = r2.g;
            this.g = r2.h;
            this.h = r2.i;
            this.i = r2.j;
            this.j = r2.o;
            this.k = r2.p;
            this.l = r2.k;
            this.m = r2.l;
            this.n = r2.m;
            this.o = r2.n;
            this.p = r2.q;
            this.q = r2.r;
        }

        /* synthetic */ b(z4 r1, a r2) {
            this(r1);
        }

        public b a(float r1) {
            this.m = r1;
            return this;
        }

        public b a(float r1, int r2) {
            this.e = r1;
            this.f = r2;
            return this;
        }

        public b a(int r1) {
            this.g = r1;
            return this;
        }

        public b a(Bitmap r1) {
            this.b = r1;
            return this;
        }

        public b a(Layout.Alignment r1) {
            this.d = r1;
            return this;
        }

        public b a(CharSequence r1) {
            this.a = r1;
            return this;
        }

        public z4 a() {
            return new z4(this.a, this.c, this.d, this.b, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, null);
        }

        public b b() {
            this.n = false;
            return this;
        }

        public b b(float r1) {
            this.h = r1;
            return this;
        }

        public b b(float r1, int r2) {
            this.k = r1;
            this.j = r2;
            return this;
        }

        public b b(int r1) {
            this.i = r1;
            return this;
        }

        public b b(Layout.Alignment r1) {
            this.c = r1;
            return this;
        }

        public int c() {
            return this.g;
        }

        public b c(float r1) {
            this.q = r1;
            return this;
        }

        public b c(int r1) {
            this.p = r1;
            return this;
        }

        public int d() {
            return this.i;
        }

        public b d(float r1) {
            this.l = r1;
            return this;
        }

        public b d(int r1) {
            this.o = r1;
            this.n = true;
            return this;
        }

        public CharSequence e() {
            return this.a;
        }
    }

    static {
        s = new b().a("").a();
        t = new ib0();
    }

    private z4(CharSequence r5, Layout.Alignment r6, Layout.Alignment r7, Bitmap r8, float r9, int r10, int r11, float r12, int r13, int r14, float r15, float r16, float r17, boolean r18, int r19, int r20, float r21) {
        if (r5 != null) goto L5;
        a1.a(r8);
    L10:
        if ((r5 instanceof Spanned) == false) goto L13;
        CharSequence r1 = SpannedString.valueOf(r5);
    L12:
        this.a = r1;
        this.b = r6;
        this.c = r7;
        this.d = r8;
        this.f = r9;
        this.g = r10;
        this.h = r11;
        this.i = r12;
        this.j = r13;
        this.k = r16;
        this.l = r17;
        this.m = r18;
        this.n = r19;
        this.o = r14;
        this.p = r15;
        this.q = r20;
        this.r = r21;
        return;
    L13:
        if (r5 == null) goto L15;
        r1 = r5.toString();
        goto L12
    L15:
        r1 = null;
        goto L12
    L5:
        if (r8 != null) goto L7;
        boolean r3 = true;
    L8:
        a1.a(r3);
        goto L10
    L7:
        r3 = false;
        goto L8
    }

    /* synthetic */ z4(CharSequence r1, Layout.Alignment r2, Layout.Alignment r3, Bitmap r4, float r5, int r6, int r7, float r8, int r9, int r10, float r11, float r12, float r13, boolean r14, int r15, int r16, float r17, a r18) {
        this(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    }

    private static final z4 a(Bundle r5) {
        b r0 = new b();
        CharSequence r2 = r5.getCharSequence(a(0));
        if (r2 == null) goto L5;
        r0.a(r2);
    L5:
        Layout.Alignment r3 = (Layout.Alignment) r5.getSerializable(a(1));
        if (r3 == null) goto L8;
        r0.b(r3);
    L8:
        Layout.Alignment r4 = (Layout.Alignment) r5.getSerializable(a(2));
        if (r4 == null) goto L11;
        r0.a(r4);
    L11:
        Bitmap r6 = (Bitmap) r5.getParcelable(a(3));
        if (r6 == null) goto L15;
        r0.a(r6);
    L15:
        if (r5.containsKey(a(4)) == false) goto L20;
        if (r5.containsKey(a(5)) == false) goto L20;
        r0.a(r5.getFloat(a(4)), r5.getInt(a(5)));
    L20:
        if (r5.containsKey(a(6)) == false) goto L23;
        r0.a(r5.getInt(a(6)));
    L23:
        if (r5.containsKey(a(7)) == false) goto L26;
        r0.b(r5.getFloat(a(7)));
    L26:
        if (r5.containsKey(a(8)) == false) goto L29;
        r0.b(r5.getInt(a(8)));
    L29:
        if (r5.containsKey(a(10)) == false) goto L34;
        if (r5.containsKey(a(9)) == false) goto L34;
        r0.b(r5.getFloat(a(10)), r5.getInt(a(9)));
    L34:
        if (r5.containsKey(a(11)) == false) goto L37;
        r0.d(r5.getFloat(a(11)));
    L37:
        if (r5.containsKey(a(12)) == false) goto L40;
        r0.a(r5.getFloat(a(12)));
    L40:
        if (r5.containsKey(a(13)) == false) goto L43;
        r0.d(r5.getInt(a(13)));
    L43:
        if (r5.getBoolean(a(14), false) == true) goto L46;
        r0.b();
    L46:
        if (r5.containsKey(a(15)) == false) goto L49;
        r0.c(r5.getInt(a(15)));
    L49:
        if (r5.containsKey(a(16)) == false) goto L52;
        r0.c(r5.getFloat(a(16)));
    L52:
        return r0.a();
    }

    private static String a(int r1) {
        return Integer.toString(r1, 36);
    }

    public static /* synthetic */ z4 b(Bundle r0) {
        return a(r0);
    }

    public b a() {
        return new b(this, null);
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L54:
        return false;
    L8:
        if (z4.class != r5.getClass()) goto L54;
        z4 r6 = (z4) r5;
        if (TextUtils.equals(this.a, r6.a) == true) goto L13;
    L52:
        return false;
    L13:
        if (this.b != r6.b) goto L52;
        if (this.c != r6.c) goto L52;
        Bitmap r2 = this.d;
        if (r2 == null) goto L19;
        Bitmap r3 = r6.d;
        if (r3 == null) goto L52;
        if (r2.sameAs(r3) == false) goto L52;
    L26:
        if (this.f != r6.f) goto L52;
        if (this.g != r6.g) goto L52;
        if (this.h != r6.h) goto L52;
        if (this.i != r6.i) goto L52;
        if (this.j != r6.j) goto L52;
        if (this.k != r6.k) goto L52;
        if (this.l != r6.l) goto L52;
        if (this.m != r6.m) goto L52;
        if (this.n != r6.n) goto L52;
        if (this.o != r6.o) goto L52;
        if (this.p != r6.p) goto L52;
        if (this.q != r6.q) goto L52;
        if (this.r != r6.r) goto L52;
        return true;
    L19:
        if (r6.d != null) goto L52;
        goto L52
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.a, this.b, this.c, this.d, Float.valueOf(this.f), Integer.valueOf(this.g), Integer.valueOf(this.h), Float.valueOf(this.i), Integer.valueOf(this.j), Float.valueOf(this.k), Float.valueOf(this.l), Boolean.valueOf(this.m), Integer.valueOf(this.n), Integer.valueOf(this.o), Float.valueOf(this.p), Integer.valueOf(this.q), Float.valueOf(this.r)});
    }
}
