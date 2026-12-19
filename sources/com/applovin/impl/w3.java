package com.applovin.impl;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public abstract class w3 {
    private static final w3 a = null;
    private static final w3 b = null;
    private static final w3 c = null;

    class a extends w3 {
        a() {
            super(null);
        }

        w3 a(int r1) {
            if (r1 < 0) goto L8;
            if (r1 <= 0) goto L7;
            return w3.b();
        L7:
            return w3.c();
        L8:
            return w3.a();
        }

        @Override // com.applovin.impl.w3
        public w3 a(int r1, int r2) {
            return a(pb.a(r1, r2));
        }

        @Override // com.applovin.impl.w3
        public w3 a(long r1, long r3) {
            return a(nc.a(r1, r3));
        }

        @Override // com.applovin.impl.w3
        public w3 a(Object r1, Object r2, Comparator r3) {
            return a(r3.compare(r1, r2));
        }

        @Override // com.applovin.impl.w3
        public w3 a(boolean r1, boolean r2) {
            return a(i2.a(r1, r2));
        }

        @Override // com.applovin.impl.w3
        public w3 b(boolean r1, boolean r2) {
            return a(i2.a(r2, r1));
        }

        @Override // com.applovin.impl.w3
        public int d() {
            return 0;
        }
    }

    private static final class b extends w3 {
        final int d;

        b(int r2) {
            super(null);
            this.d = r2;
        }

        @Override // com.applovin.impl.w3
        public w3 a(int r1, int r2) {
            return this;
        }

        @Override // com.applovin.impl.w3
        public w3 a(long r1, long r3) {
            return this;
        }

        @Override // com.applovin.impl.w3
        public w3 a(Object r1, Object r2, Comparator r3) {
            return this;
        }

        @Override // com.applovin.impl.w3
        public w3 a(boolean r1, boolean r2) {
            return this;
        }

        @Override // com.applovin.impl.w3
        public w3 b(boolean r1, boolean r2) {
            return this;
        }

        @Override // com.applovin.impl.w3
        public int d() {
            return this.d;
        }
    }

    static {
        a = new a();
        b = new b(-1);
        c = new b(1);
    }

    private w3() {
    }

    /* synthetic */ w3(a r1) {
        this();
    }

    static /* synthetic */ w3 a() {
        return b;
    }

    static /* synthetic */ w3 b() {
        return c;
    }

    static /* synthetic */ w3 c() {
        return a;
    }

    public static w3 e() {
        return a;
    }

    public abstract w3 a(int r1, int r2);

    public abstract w3 a(long r1, long r3);

    public abstract w3 a(Object r1, Object r2, Comparator r3);

    public abstract w3 a(boolean r1, boolean r2);

    public abstract w3 b(boolean r1, boolean r2);

    public abstract int d();
}
