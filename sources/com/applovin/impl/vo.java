package com.applovin.impl;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import com.applovin.exoplayer2.common.base.MoreObjects;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class vo implements m2 {
    public static final m2.a A = null;
    public static final vo y = null;
    public static final vo z = null;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final boolean l;
    public final ab m;
    public final ab n;
    public final int o;
    public final int p;
    public final int q;
    public final ab r;
    public final ab s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final boolean w;
    public final eb x;

    public static class a {
        private int a;
        private int b;
        private int c;
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;
        private int i;
        private int j;
        private boolean k;
        private ab l;
        private ab m;
        private int n;
        private int o;
        private int p;
        private ab q;
        private ab r;
        private int s;
        private boolean t;
        private boolean u;
        private boolean v;
        private eb w;

        public a() {
            this.a = Integer.MAX_VALUE;
            this.b = Integer.MAX_VALUE;
            this.c = Integer.MAX_VALUE;
            this.d = Integer.MAX_VALUE;
            this.i = Integer.MAX_VALUE;
            this.j = Integer.MAX_VALUE;
            this.k = true;
            this.l = ab.h();
            this.m = ab.h();
            this.n = 0;
            this.o = Integer.MAX_VALUE;
            this.p = Integer.MAX_VALUE;
            this.q = ab.h();
            this.r = ab.h();
            this.s = 0;
            this.t = false;
            this.u = false;
            this.v = false;
            this.w = eb.h();
        }

        public a(Context r2) {
            this();
            a(r2);
            a(r2, true);
        }

        protected a(Bundle r5) {
            String r0 = vo.a(6);
            vo r1 = vo.y;
            this.a = r5.getInt(r0, r1.a);
            this.b = r5.getInt(vo.a(7), r1.b);
            this.c = r5.getInt(vo.a(8), r1.c);
            this.d = r5.getInt(vo.a(9), r1.d);
            this.e = r5.getInt(vo.a(10), r1.f);
            this.f = r5.getInt(vo.a(11), r1.g);
            this.g = r5.getInt(vo.a(12), r1.h);
            this.h = r5.getInt(vo.a(13), r1.i);
            this.i = r5.getInt(vo.a(14), r1.j);
            this.j = r5.getInt(vo.a(15), r1.k);
            this.k = r5.getBoolean(vo.a(16), r1.l);
            this.l = ab.c((String[]) MoreObjects.firstNonNull(r5.getStringArray(vo.a(17)), new String[0]));
            this.m = a((String[]) MoreObjects.firstNonNull(r5.getStringArray(vo.a(1)), new String[0]));
            this.n = r5.getInt(vo.a(2), r1.o);
            this.o = r5.getInt(vo.a(18), r1.p);
            this.p = r5.getInt(vo.a(19), r1.q);
            this.q = ab.c((String[]) MoreObjects.firstNonNull(r5.getStringArray(vo.a(20)), new String[0]));
            this.r = a((String[]) MoreObjects.firstNonNull(r5.getStringArray(vo.a(3)), new String[0]));
            this.s = r5.getInt(vo.a(4), r1.t);
            this.t = r5.getBoolean(vo.a(5), r1.u);
            this.u = r5.getBoolean(vo.a(21), r1.v);
            this.v = r5.getBoolean(vo.a(22), r1.w);
            this.w = eb.a(pb.a((int[]) MoreObjects.firstNonNull(r5.getIntArray(vo.a(23)), new int[0])));
        }

        static /* synthetic */ int a(a r0) {
            return r0.a;
        }

        private static ab a(String[] r4) {
            ab.a r0 = ab.f();
            String[] r5 = (String[]) a1.a(r4);
            int r1 = r5.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L6;
            r0.b(yp.f((String) a1.a(r5[r2])));
            r2 = r2 + 1;
            goto L3
        L6:
            return r0.a();
        }

        static /* synthetic */ int b(a r0) {
            return r0.j;
        }

        private void b(Context r3) {
            if (yp.a < 23) goto L5;
        L7:
            CaptioningManager r4 = (CaptioningManager) r3.getSystemService("captioning");
            if (r4 != null) goto L10;
            return;
        L10:
            if (r4.isEnabled() == false) goto L18;
            this.s = 1088;
            Locale r5 = r4.getLocale();
            if (r5 == null) goto L17;
            this.r = ab.a(yp.a(r5));
            return;
        L17:
            return;
        L18:
            return;
        L5:
            if (Looper.myLooper() != null) goto L7;
        }

        static /* synthetic */ boolean c(a r0) {
            return r0.k;
        }

        static /* synthetic */ ab d(a r0) {
            return r0.l;
        }

        static /* synthetic */ ab e(a r0) {
            return r0.m;
        }

        static /* synthetic */ int f(a r0) {
            return r0.n;
        }

        static /* synthetic */ int g(a r0) {
            return r0.o;
        }

        static /* synthetic */ int h(a r0) {
            return r0.p;
        }

        static /* synthetic */ ab i(a r0) {
            return r0.q;
        }

        static /* synthetic */ ab j(a r0) {
            return r0.r;
        }

        static /* synthetic */ int k(a r0) {
            return r0.s;
        }

        static /* synthetic */ int l(a r0) {
            return r0.b;
        }

        static /* synthetic */ boolean m(a r0) {
            return r0.t;
        }

        static /* synthetic */ boolean n(a r0) {
            return r0.u;
        }

        static /* synthetic */ boolean o(a r0) {
            return r0.v;
        }

        static /* synthetic */ eb p(a r0) {
            return r0.w;
        }

        static /* synthetic */ int q(a r0) {
            return r0.c;
        }

        static /* synthetic */ int r(a r0) {
            return r0.d;
        }

        static /* synthetic */ int s(a r0) {
            return r0.e;
        }

        static /* synthetic */ int t(a r0) {
            return r0.f;
        }

        static /* synthetic */ int u(a r0) {
            return r0.g;
        }

        static /* synthetic */ int v(a r0) {
            return r0.h;
        }

        static /* synthetic */ int w(a r0) {
            return r0.i;
        }

        public a a(int r1, int r2, boolean r3) {
            this.i = r1;
            this.j = r2;
            this.k = r3;
            return this;
        }

        public a a(Context r3) {
            if (yp.a < 19) goto L5;
            b(r3);
        L5:
            return this;
        }

        public a a(Context r2, boolean r3) {
            Point r4 = yp.c(r2);
            return a(r4.x, r4.y, r3);
        }

        public vo a() {
            return new vo(this);
        }
    }

    static {
        vo r0 = new a().a();
        y = r0;
        z = r0;
        A = new s80();
    }

    protected vo(a r2) {
        this.a = a.a(r2);
        this.b = a.l(r2);
        this.c = a.q(r2);
        this.d = a.r(r2);
        this.f = a.s(r2);
        this.g = a.t(r2);
        this.h = a.u(r2);
        this.i = a.v(r2);
        this.j = a.w(r2);
        this.k = a.b(r2);
        this.l = a.c(r2);
        this.m = a.d(r2);
        this.n = a.e(r2);
        this.o = a.f(r2);
        this.p = a.g(r2);
        this.q = a.h(r2);
        this.r = a.i(r2);
        this.s = a.j(r2);
        this.t = a.k(r2);
        this.u = a.m(r2);
        this.v = a.n(r2);
        this.w = a.o(r2);
        this.x = a.p(r2);
    }

    private static /* synthetic */ vo a(Bundle r1) {
        return new a(r1).a();
    }

    static /* synthetic */ String a(int r0) {
        return b(r0);
    }

    private static String b(int r1) {
        return Integer.toString(r1, 36);
    }

    public static /* synthetic */ vo c(Bundle r0) {
        return a(r0);
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L59:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L59;
        vo r6 = (vo) r5;
        if (this.a == r6.a) goto L13;
    L57:
        return false;
    L13:
        if (this.b != r6.b) goto L57;
        if (this.c != r6.c) goto L57;
        if (this.d != r6.d) goto L57;
        if (this.f != r6.f) goto L57;
        if (this.g != r6.g) goto L57;
        if (this.h != r6.h) goto L57;
        if (this.i != r6.i) goto L57;
        if (this.l != r6.l) goto L57;
        if (this.j != r6.j) goto L57;
        if (this.k != r6.k) goto L57;
        if (this.m.equals(r6.m) == false) goto L57;
        if (this.n.equals(r6.n) == false) goto L57;
        if (this.o != r6.o) goto L57;
        if (this.p != r6.p) goto L57;
        if (this.q != r6.q) goto L57;
        if (this.r.equals(r6.r) == false) goto L57;
        if (this.s.equals(r6.s) == false) goto L57;
        if (this.t != r6.t) goto L57;
        if (this.u != r6.u) goto L57;
        if (this.v != r6.v) goto L57;
        if (this.w != r6.w) goto L57;
        if (this.x.equals(r6.x) == false) goto L57;
        return true;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((((this.a + 31) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + this.i) * 31) + (this.l ? 1 : 0)) * 31) + this.j) * 31) + this.k) * 31) + this.m.hashCode()) * 31) + this.n.hashCode()) * 31) + this.o) * 31) + this.p) * 31) + this.q) * 31) + this.r.hashCode()) * 31) + this.s.hashCode()) * 31) + this.t) * 31) + (this.u ? 1 : 0)) * 31) + (this.v ? 1 : 0)) * 31) + (this.w ? 1 : 0)) * 31) + this.x.hashCode();
    }
}
