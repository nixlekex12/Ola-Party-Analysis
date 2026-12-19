package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class sb {

    class a extends qp {
        boolean a;
        final /* synthetic */ Object b;

        a(Object r1) {
            this.b = r1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.a;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.a == true) goto L7;
            this.a = true;
            return this.b;
        L7:
            throw new NoSuchElementException();
        }
    }

    private static final class b extends com.applovin.impl.c {
        static final rp f = null;
        private final Object[] c;
        private final int d;

        static {
            f = new b(new Object[0], 0, 0, 0);
        }

        b(Object[] r1, int r2, int r3, int r4) {
            super(r3, r4);
            this.c = r1;
            this.d = r2;
        }

        @Override // com.applovin.impl.c
        protected Object a(int r3) {
            return this.c[this.d + r3];
        }
    }

    private static final enum c extends Enum implements Iterator {
        public static final c a = null;
        private static final /* synthetic */ c[] b = null;

        static {
            a = new c("INSTANCE", 0);
            b = a();
        }

        private c(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ c[] a() {
            return new c[]{a};
        }

        public static c valueOf(String r1) {
            return (c) Enum.valueOf(c.class, r1);
        }

        public static c[] values() {
            return (c[]) b.clone();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            n3.a(false);
        }
    }

    static qp a() {
        return b();
    }

    public static qp a(Object r1) {
        return new a(r1);
    }

    public static Object a(Iterator r1, Object r2) {
        if (r1.hasNext() == true) goto L5;
        return r2;
    L5:
        return r1.next();
    }

    static void a(Iterator r1) {
        Preconditions.checkNotNull(r1);
    L4:
        if (r1.hasNext() == false) goto L6;
        r1.next();
        r1.remove();
        goto L4
    }

    public static boolean a(Collection r2, Iterator r3) {
        Preconditions.checkNotNull(r2);
        Preconditions.checkNotNull(r3);
        boolean r0 = false;
    L4:
        if (r3.hasNext() == false) goto L6;
        r0 = r0 | r2.add(r3.next());
        goto L4
    L6:
        return r0;
    }

    public static boolean a(Iterator r2, Collection r3) {
        Preconditions.checkNotNull(r3);
        boolean r0 = false;
    L4:
        if (r2.hasNext() == false) goto L8;
        if (r3.contains(r2.next()) == false) goto L4;
        r2.remove();
        r0 = true;
        goto L4
    L8:
        return r0;
    }

    public static boolean a(Iterator r3, Iterator r4) {
    L3:
        if (r3.hasNext() == false) goto L11;
        if (r4.hasNext() == false) goto L6;
        if (Objects.equal(r3.next(), r4.next()) == true) goto L3;
        return false;
    L6:
        return false;
    L11:
        return !r4.hasNext();
    }

    static rp b() {
        return b.f;
    }

    public static Object b(Iterator r2) {
    L2:
        Object r0 = r2.next();
        if (r2.hasNext() == true) goto L2;
        return r0;
    }

    static Object c(Iterator r1) {
        if (r1.hasNext() == false) goto L6;
        Object r0 = r1.next();
        r1.remove();
        return r0;
    L6:
        return null;
    }

    static Iterator c() {
        return c.a;
    }

    public static String d(Iterator r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append('[');
        boolean r1 = true;
    L4:
        if (r3.hasNext() == false) goto L8;
        if (r1 == true) goto L7;
        r0.append(", ");
    L7:
        r1 = false;
        r0.append(r3.next());
        goto L4
    L8:
        r0.append(']');
        return r0.toString();
    }
}
