package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class ji extends cb {
    static final cb i = null;
    private final transient int[] f;
    final transient Object[] g;
    private final transient int h;

    static class a extends eb {
        private final transient cb c;
        private final transient Object[] d;
        private final transient int f;
        private final transient int g;

        /* JADX INFO: renamed from: com.applovin.impl.ji$a$a, reason: collision with other inner class name */
        class C0124a extends ab {
            final /* synthetic */ a c;

            C0124a(a r1) {
                this.c = r1;
            }

            public Map.Entry b(int r4) {
                Preconditions.checkElementIndex(r4, a.a(this.c));
                int r5 = r4 * 2;
                return new AbstractMap.SimpleImmutableEntry(a.b(this.c)[a.c(this.c) + r5], a.b(this.c)[r5 + (a.c(this.c) ^ 1)]);
            }

            @Override // com.applovin.impl.ya
            public boolean e() {
                return true;
            }

            @Override // java.util.List
            public /* bridge */ /* synthetic */ Object get(int r1) {
                return b(r1);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return a.a(this.c);
            }
        }

        a(cb r1, Object[] r2, int r3, int r4) {
            this.c = r1;
            this.d = r2;
            this.f = r3;
            this.g = r4;
        }

        static /* synthetic */ int a(a r0) {
            return r0.g;
        }

        static /* synthetic */ Object[] b(a r0) {
            return r0.d;
        }

        static /* synthetic */ int c(a r0) {
            return r0.f;
        }

        @Override // com.applovin.impl.ya
        int a(Object[] r2, int r3) {
            return a().a(r2, r3);
        }

        @Override // com.applovin.impl.ya, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object r4) {
            if ((r4 instanceof Map.Entry) == false) goto L10;
            Map.Entry r5 = (Map.Entry) r4;
            Object r0 = r5.getKey();
            Object r6 = r5.getValue();
            if (r6 != null) goto L7;
            return false;
        L7:
            if (r6.equals(this.c.get(r0)) == false) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }

        @Override // com.applovin.impl.ya
        boolean e() {
            return true;
        }

        @Override // com.applovin.impl.eb
        ab f() {
            return new C0124a(this);
        }

        @Override // com.applovin.impl.eb, com.applovin.impl.ya, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public qp iterator() {
            return a().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.g;
        }
    }

    static final class b extends eb {
        private final transient cb c;
        private final transient ab d;

        b(cb r1, ab r2) {
            this.c = r1;
            this.d = r2;
        }

        @Override // com.applovin.impl.ya
        int a(Object[] r2, int r3) {
            return a().a(r2, r3);
        }

        @Override // com.applovin.impl.eb, com.applovin.impl.ya
        public ab a() {
            return this.d;
        }

        @Override // com.applovin.impl.ya, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object r2) {
            if (this.c.get(r2) == null) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.applovin.impl.ya
        boolean e() {
            return true;
        }

        @Override // com.applovin.impl.eb, com.applovin.impl.ya, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public qp iterator() {
            return a().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.c.size();
        }
    }

    static final class c extends ab {
        private final transient Object[] c;
        private final transient int d;
        private final transient int f;

        c(Object[] r1, int r2, int r3) {
            this.c = r1;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.applovin.impl.ya
        boolean e() {
            return true;
        }

        @Override // java.util.List
        public Object get(int r3) {
            Preconditions.checkElementIndex(r3, this.f);
            return this.c[(r3 * 2) + this.d];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f;
        }
    }

    static {
        i = new ji(null, new Object[0], 0);
    }

    private ji(int[] r1, Object[] r2, int r3) {
        this.f = r1;
        this.g = r2;
        this.h = r3;
    }

    static ji a(int r3, Object[] r4) {
        if (r3 != 0) goto L6;
        return (ji) i;
    L6:
        if (r3 != 1) goto L9;
        n3.a(r4[0], r4[1]);
        return new ji(null, r4, 1);
    L9:
        Preconditions.checkPositionIndex(r3, r4.length >> 1);
        return new ji(a(r4, r3, eb.a(r3), 0), r4, r3);
    }

    static Object a(int[] r4, Object[] r5, int r6, int r7, Object r8) {
        if (r8 != null) goto L6;
        return null;
    L6:
        if (r6 == 1) goto L8;
        if (r4 != null) goto L13;
        return null;
    L13:
        int r9 = r4.length - 1;
        int r10 = ia.a(r8.hashCode());
    L14:
        int r11 = r10 & r9;
        int r2 = r4[r11];
        if (r2 == (-1)) goto L16;
        if (r5[r2].equals(r8) == true) goto L20;
        r10 = r11 + 1;
        goto L14
    L20:
        return r5[r2 ^ 1];
    L16:
        return null;
    L8:
        if (r5[r7].equals(r8) == true) goto L10;
        return null;
    L10:
        return r5[r7 ^ 1];
    }

    static int[] a(Object[] r10, int r11, int r12, int r13) {
        if (r11 != 1) goto L6;
        n3.a(r10[r13], r10[r13 ^ 1]);
        return null;
    L6:
        int r1 = r12 - 1;
        int[] r14 = new int[r12];
        Arrays.fill(r14, -1);
        int r3 = 0;
    L7:
        if (r3 >= r11) goto L17;
        int r4 = r3 * 2;
        int r5 = r4 + r13;
        Object r6 = r10[r5];
        Object r7 = r10[r4 + (r13 ^ 1)];
        n3.a(r6, r7);
        int r8 = ia.a(r6.hashCode());
    L9:
        int r9 = r8 & r1;
        int r15 = r14[r9];
        if (r15 == (-1)) goto L11;
        if (r10[r15].equals(r6) == true) goto L16;
        r8 = r9 + 1;
        goto L9
    L16:
        throw new IllegalArgumentException("Multiple entries with same key: " + r6 + ContainerUtils.KEY_VALUE_DELIMITER + r7 + " and " + r10[r15] + ContainerUtils.KEY_VALUE_DELIMITER + r10[r15 ^ 1]);
    L11:
        r14[r9] = r5;
        r3 = r3 + 1;
        goto L7
    L17:
        return r14;
    }

    @Override // com.applovin.impl.cb
    eb b() {
        return new a(this, this.g, 0, this.h);
    }

    @Override // com.applovin.impl.cb
    eb c() {
        return new b(this, new c(this.g, 0, this.h));
    }

    @Override // com.applovin.impl.cb
    ya d() {
        return new c(this.g, 1, this.h);
    }

    @Override // com.applovin.impl.cb
    boolean f() {
        return false;
    }

    @Override // com.applovin.impl.cb, java.util.Map
    public Object get(Object r5) {
        return a(this.f, this.g, this.h, 0, r5);
    }

    @Override // java.util.Map
    public int size() {
        return this.h;
    }
}
