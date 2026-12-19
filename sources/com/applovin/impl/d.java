package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends qp {
    private b a;
    private Object b;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[b.values().length];
            a = r0;
            r0[b.c.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            a[b.a.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    private static final enum b extends Enum {
        public static final b a = null;
        public static final b b = null;
        public static final b c = null;
        public static final b d = null;
        private static final /* synthetic */ b[] f = null;

        static {
            a = new b("READY", 0);
            b = new b("NOT_READY", 1);
            c = new b("DONE", 2);
            d = new b("FAILED", 3);
            f = a();
        }

        private b(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ b[] a() {
            return new b[]{a, b, c, d};
        }

        public static b valueOf(String r1) {
            return (b) Enum.valueOf(b.class, r1);
        }

        public static b[] values() {
            return (b[]) f.clone();
        }
    }

    protected d() {
        this.a = b.b;
    }

    private boolean c() {
        this.a = b.d;
        this.b = a();
        if (this.a == b.c) goto L6;
        this.a = b.a;
        return true;
    L6:
        return false;
    }

    protected abstract Object a();

    protected final Object b() {
        this.a = b.c;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a == b.d) goto L5;
        boolean r0 = true;
    L6:
        Preconditions.checkState(r0);
        int r1 = a.a[this.a.ordinal()];
        if (r1 != 1) goto L9;
        return false;
    L9:
        if (r1 != 2) goto L11;
        return true;
    L11:
        return c();
    L5:
        r0 = false;
        goto L6
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext() == false) goto L7;
        this.a = b.b;
        Object r0 = this.b;
        this.b = null;
        return r0;
    L7:
        throw new NoSuchElementException();
    }
}
