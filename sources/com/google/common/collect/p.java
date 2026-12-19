package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class p {
    private static final p a = null;
    private static final p b = null;
    private static final p c = null;

    class a extends p {
        a() {
            super(null);
        }

        @Override // com.google.common.collect.p
        public p d(Comparable<?> r1, Comparable<?> r2) {
            return g(r1.compareTo(r2));
        }

        @Override // com.google.common.collect.p
        public int e() {
            return 0;
        }

        p g(int r1) {
            if (r1 < 0) goto L8;
            if (r1 <= 0) goto L7;
            return p.b();
        L7:
            return p.c();
        L8:
            return p.a();
        }
    }

    private static final class b extends p {
        final int d;

        b(int r2) {
            super(null);
            this.d = r2;
        }

        @Override // com.google.common.collect.p
        public p d(Comparable<?> r1, Comparable<?> r2) {
            return this;
        }

        @Override // com.google.common.collect.p
        public int e() {
            return this.d;
        }
    }

    static {
        a = new a();
        b = new b(-1);
        c = new b(1);
    }

    private p() {
    }

    /* synthetic */ p(a r1) {
        this();
    }

    static /* synthetic */ p a() {
        return b;
    }

    static /* synthetic */ p b() {
        return c;
    }

    static /* synthetic */ p c() {
        return a;
    }

    public static p f() {
        return a;
    }

    public abstract p d(Comparable<?> r1, Comparable<?> r2);

    public abstract int e();
}
