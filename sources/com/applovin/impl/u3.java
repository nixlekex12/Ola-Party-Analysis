package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class u3 extends AbstractMap implements Serializable {
    private transient int[] a;
    transient long[] b;
    transient Object[] c;
    transient Object[] d;
    transient float f;
    transient int g;
    private transient int h;
    private transient int i;
    private transient Set j;
    private transient Set k;
    private transient Collection l;

    class a extends e {
        final /* synthetic */ u3 f;

        a(u3 r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.applovin.impl.u3.e
        Object a(int r2) {
            return this.f.c[r2];
        }
    }

    class b extends e {
        final /* synthetic */ u3 f;

        b(u3 r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.applovin.impl.u3.e
        /* bridge */ /* synthetic */ Object a(int r1) {
            return b(r1);
        }

        Map.Entry b(int r3) {
            return new g(this.f, r3);
        }
    }

    class c extends e {
        final /* synthetic */ u3 f;

        c(u3 r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.applovin.impl.u3.e
        Object a(int r2) {
            return this.f.d[r2];
        }
    }

    class d extends AbstractSet {
        final /* synthetic */ u3 a;

        d(u3 r1) {
            this.a = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r4) {
            if ((r4 instanceof Map.Entry) == false) goto L10;
            Map.Entry r5 = (Map.Entry) r4;
            int r0 = u3.a(this.a, r5.getKey());
            if (r0 != (-1)) goto L7;
            return false;
        L7:
            if (Objects.equal(this.a.d[r0], r5.getValue()) == false) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return this.a.e();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r3) {
            if ((r3 instanceof Map.Entry) == false) goto L10;
            Map.Entry r4 = (Map.Entry) r3;
            int r0 = u3.a(this.a, r4.getKey());
            if (r0 != (-1)) goto L7;
            return false;
        L7:
            if (Objects.equal(this.a.d[r0], r4.getValue()) == false) goto L13;
            u3.a(this.a, r0);
            return true;
        L13:
            return false;
        L10:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return u3.a(this.a);
        }
    }

    private abstract class e implements Iterator {
        int a;
        int b;
        int c;
        final /* synthetic */ u3 d;

        private e(u3 r2) {
            this.d = r2;
            this.a = r2.g;
            this.b = r2.f();
            this.c = -1;
        }

        /* synthetic */ e(u3 r1, a r2) {
            this(r1);
        }

        private void a() {
            if (this.d.g != this.a) goto L6;
            return;
        L6:
            throw new ConcurrentModificationException();
        }

        abstract Object a(int r1);

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b < 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            a();
            if (hasNext() == false) goto L7;
            int r0 = this.b;
            this.c = r0;
            Object r1 = a(r0);
            this.b = this.d.b(this.b);
            return r1;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            if (this.c < 0) goto L5;
            boolean r0 = true;
        L6:
            n3.a(r0);
            this.a++;
            u3.a(this.d, this.c);
            this.b = this.d.a(this.b, this.c);
            this.c = -1;
            return;
        L5:
            r0 = false;
            goto L6
        }
    }

    class f extends AbstractSet {
        final /* synthetic */ u3 a;

        f(u3 r1) {
            this.a = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r2) {
            return this.a.containsKey(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return this.a.h();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r2) {
            int r3 = u3.a(this.a, r2);
            if (r3 != (-1)) goto L6;
            return false;
        L6:
            u3.a(this.a, r3);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return u3.a(this.a);
        }
    }

    final class g extends com.applovin.impl.g {
        private final Object a;
        private int b;
        final /* synthetic */ u3 c;

        g(u3 r1, int r2) {
            this.c = r1;
            this.a = r1.c[r2];
            this.b = r2;
        }

        private void a() {
            int r0 = this.b;
            if (r0 != (-1)) goto L5;
        L8:
            this.b = u3.a(this.c, this.a);
            return;
        L5:
            if (r0 >= this.c.size()) goto L8;
            if (Objects.equal(this.a, this.c.c[this.b]) == false) goto L8;
        }

        @Override // com.applovin.impl.g, java.util.Map.Entry
        public Object getKey() {
            return this.a;
        }

        @Override // com.applovin.impl.g, java.util.Map.Entry
        public Object getValue() {
            a();
            int r0 = this.b;
            if (r0 != (-1)) goto L6;
            return null;
        L6:
            return this.c.d[r0];
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object r4) {
            a();
            int r0 = this.b;
            if (r0 != (-1)) goto L6;
            this.c.put(this.a, r4);
            return null;
        L6:
            Object[] r1 = this.c.d;
            Object r2 = r1[r0];
            r1[r0] = r4;
            return r2;
        }
    }

    class h extends AbstractCollection {
        final /* synthetic */ u3 a;

        h(u3 r1) {
            this.a = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return this.a.i();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return u3.a(this.a);
        }
    }

    u3() {
        a(3, 1.0f);
    }

    private static int a(long r1) {
        return (int) (r1 >>> 32);
    }

    static /* synthetic */ int a(u3 r0) {
        return r0.i;
    }

    static /* synthetic */ int a(u3 r0, Object r1) {
        return r0.a(r1);
    }

    private int a(Object r6) {
        int r0 = ia.a(r6);
        int r1 = this.a[g() & r0];
    L4:
        if (r1 == (-1)) goto L11;
        long r3 = this.b[r1];
        if (a(r3) != r0) goto L10;
        if (Objects.equal(r6, this.c[r1]) == false) goto L10;
        return r1;
    L10:
        r1 = b(r3);
        goto L4
    L11:
        return -1;
    }

    private static long a(long r4, int r6) {
        return (r4 & (-4294967296L)) | (((long) r6) & 4294967295L);
    }

    public static u3 a() {
        return new u3();
    }

    static /* synthetic */ Object a(u3 r0, int r1) {
        return r0.f(r1);
    }

    private Object a(Object r10, int r11) {
        int r0 = g() & r11;
        int r1 = this.a[r0];
        if (r1 != (-1)) goto L5;
        return null;
    L5:
        int r4 = -1;
    L7:
        if (a(this.b[r1]) == r11) goto L9;
    L16:
        int r5 = b(this.b[r1]);
        if (r5 == (-1)) goto L18;
        r4 = r1;
        r1 = r5;
        goto L7
    L18:
        return null;
    L9:
        if (Objects.equal(r10, this.c[r1]) == false) goto L16;
        Object r12 = this.d[r1];
        if (r4 != (-1)) goto L13;
        this.a[r0] = b(this.b[r1]);
    L14:
        c(r1);
        this.i--;
        this.g++;
        return r12;
    L13:
        long[] r13 = this.b;
        r13[r4] = a(r13[r4], b(r13[r1]));
        goto L14
    }

    private static int b(long r0) {
        return (int) r0;
    }

    private static long[] d(int r2) {
        long[] r3 = new long[r2];
        Arrays.fill(r3, -1);
        return r3;
    }

    private static int[] e(int r1) {
        int[] r2 = new int[r1];
        Arrays.fill(r2, -1);
        return r2;
    }

    private Object f(int r5) {
        return a(this.c[r5], a(this.b[r5]));
    }

    private int g() {
        return this.a.length - 1;
    }

    private void h(int r3) {
        int r0 = this.b.length;
        if (r3 <= r0) goto L10;
        int r4 = Math.max(1, r0 >>> 1) + r0;
        if (r4 >= 0) goto L7;
        r4 = Integer.MAX_VALUE;
    L7:
        if (r4 == r0) goto L11;
        g(r4);
        return;
    L11:
        return;
    }

    private void i(int r11) {
        if (this.a.length < 1073741824) goto L6;
        this.h = Integer.MAX_VALUE;
        return;
    L6:
        int r0 = ((int) (r11 * this.f)) + 1;
        int[] r12 = e(r11);
        long[] r1 = this.b;
        int r2 = r12.length - 1;
        int r3 = 0;
    L8:
        if (r3 >= this.i) goto L10;
        int r4 = a(r1[r3]);
        int r5 = r4 & r2;
        int r6 = r12[r5];
        r12[r5] = r3;
        r1[r3] = (((long) r4) << 32) | (((long) r6) & 4294967295L);
        r3 = r3 + 1;
        goto L8
    L10:
        this.h = r0;
        this.a = r12;
    }

    int a(int r1, int r2) {
        return r1 - 1;
    }

    void a(int r1) {
    }

    void a(int r5, float r6) {
        boolean r0 = false;
        if (r5 < 0) goto L5;
        boolean r2 = true;
    L6:
        Preconditions.checkArgument(r2, "Initial capacity must be non-negative");
        if (r6 <= 0.0f) goto L9;
        r0 = true;
    L9:
        Preconditions.checkArgument(r0, "Illegal load factor");
        int r1 = ia.a(r5, r6);
        this.a = e(r1);
        this.f = r6;
        this.c = new Object[r5];
        this.d = new Object[r5];
        this.b = d(r5);
        this.h = Math.max(1, (int) (r1 * r6));
        return;
    L5:
        r2 = false;
        goto L6
    }

    void a(int r6, Object r7, Object r8, int r9) {
        this.b[r6] = (((long) r9) << 32) | 4294967295L;
        this.c[r6] = r7;
        this.d[r6] = r8;
    }

    int b(int r2) {
        int r3 = r2 + 1;
        if (r3 < this.i) goto L7;
        return -1;
    L7:
        return r3;
    }

    Set b() {
        return new d(this);
    }

    Set c() {
        return new f(this);
    }

    void c(int r8) {
        int r0 = size() - 1;
        if (r8 >= r0) goto L11;
        Object[] r4 = this.c;
        r4[r8] = r4[r0];
        Object[] r5 = this.d;
        r5[r8] = r5[r0];
        r4[r0] = null;
        r5[r0] = null;
        long[] r3 = this.b;
        long r6 = r3[r0];
        r3[r8] = r6;
        r3[r0] = -1;
        int r1 = a(r6) & g();
        int[] r2 = this.a;
        int r7 = r2[r1];
        if (r7 != r0) goto L7;
        r2[r1] = r8;
        return;
    L7:
        long r9 = this.b[r7];
        int r10 = b(r9);
        if (r10 == r0) goto L9;
        r7 = r10;
        goto L7
    L9:
        this.b[r7] = a(r9, r8);
        return;
    L11:
        this.c[r8] = null;
        this.d[r8] = null;
        this.b[r8] = -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.g++;
        Arrays.fill(this.c, 0, this.i, null);
        Arrays.fill(this.d, 0, this.i, null);
        Arrays.fill(this.a, -1);
        Arrays.fill(this.b, -1);
        this.i = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object r2) {
        if (a(r2) == (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object r4) {
        int r1 = 0;
    L4:
        if (r1 >= this.i) goto L10;
        if (Objects.equal(r4, this.d[r1]) == true) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }

    Collection d() {
        return new h(this);
    }

    Iterator e() {
        return new b(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set r0 = this.k;
        if (r0 != null) goto L6;
        Set r1 = b();
        this.k = r1;
        return r1;
    L6:
        return r0;
    }

    int f() {
        if (isEmpty() == false) goto L5;
        return -1;
    L5:
        return 0;
    }

    void g(int r5) {
        this.c = Arrays.copyOf(this.c, r5);
        this.d = Arrays.copyOf(this.d, r5);
        long[] r0 = this.b;
        int r1 = r0.length;
        long[] r2 = Arrays.copyOf(r0, r5);
        if (r5 <= r1) goto L5;
        Arrays.fill(r2, r1, r5, -1);
    L5:
        this.b = r2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object r2) {
        int r3 = a(r2);
        a(r3);
        if (r3 != (-1)) goto L6;
        return null;
    L6:
        return this.d[r3];
    }

    Iterator h() {
        return new a(this);
    }

    Iterator i() {
        return new c(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        if (this.i != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set r0 = this.j;
        if (r0 != null) goto L6;
        Set r1 = c();
        this.j = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object r12, Object r13) {
        long[] r0 = this.b;
        Object[] r1 = this.c;
        Object[] r2 = this.d;
        int r3 = ia.a(r12);
        int r4 = g() & r3;
        int r5 = this.i;
        int[] r6 = this.a;
        int r7 = r6[r4];
        if (r7 != (-1)) goto L5;
        r6[r4] = r5;
    L15:
        if (r5 == Integer.MAX_VALUE) goto L22;
        int r8 = r5 + 1;
        h(r8);
        a(r5, r12, r13, r3);
        this.i = r8;
        if (r5 < this.h) goto L19;
        i(this.a.length * 2);
    L19:
        this.g++;
        return null;
    L22:
        throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
    L5:
        long r9 = r0[r7];
        if (a(r9) == r3) goto L8;
    L11:
        int r10 = b(r9);
        if (r10 == (-1)) goto L13;
        r7 = r10;
        goto L5
    L13:
        r0[r7] = a(r9, r5);
        goto L15
    L8:
        if (Objects.equal(r12, r1[r7]) == false) goto L11;
        Object r14 = r2[r7];
        r2[r7] = r13;
        a(r7);
        return r14;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object r2) {
        return a(r2, ia.a(r2));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        Collection r0 = this.l;
        if (r0 != null) goto L6;
        Collection r1 = d();
        this.l = r1;
        return r1;
    L6:
        return r0;
    }
}
