package com.applovin.exoplayer2.common.base;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
abstract class b implements Iterator {
    private EnumC0113b a;
    private Object b;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[EnumC0113b.values().length];
            a = r0;
            r0[EnumC0113b.a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            a[EnumC0113b.c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.b$b, reason: collision with other inner class name */
    private static final enum EnumC0113b extends Enum {
        public static final EnumC0113b a = null;
        public static final EnumC0113b b = null;
        public static final EnumC0113b c = null;
        public static final EnumC0113b d = null;
        private static final /* synthetic */ EnumC0113b[] f = null;

        static {
            a = new EnumC0113b("READY", 0);
            b = new EnumC0113b("NOT_READY", 1);
            c = new EnumC0113b("DONE", 2);
            d = new EnumC0113b("FAILED", 3);
            f = a();
        }

        private EnumC0113b(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ EnumC0113b[] a() {
            return new EnumC0113b[]{a, b, c, d};
        }

        public static EnumC0113b valueOf(String r1) {
            return (EnumC0113b) Enum.valueOf(EnumC0113b.class, r1);
        }

        public static EnumC0113b[] values() {
            return (EnumC0113b[]) f.clone();
        }
    }

    protected b() {
        this.a = EnumC0113b.b;
    }

    private boolean c() {
        this.a = EnumC0113b.d;
        this.b = a();
        if (this.a == EnumC0113b.c) goto L6;
        this.a = EnumC0113b.a;
        return true;
    L6:
        return false;
    }

    protected abstract Object a();

    protected final Object b() {
        this.a = EnumC0113b.c;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a == EnumC0113b.d) goto L5;
        boolean r0 = true;
    L6:
        Preconditions.checkState(r0);
        int r1 = a.a[this.a.ordinal()];
        if (r1 != 1) goto L9;
        return true;
    L9:
        if (r1 != 2) goto L11;
        return false;
    L11:
        return c();
    L5:
        r0 = false;
        goto L6
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext() == false) goto L7;
        this.a = EnumC0113b.b;
        Object r0 = this.b;
        this.b = null;
        return r0;
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
