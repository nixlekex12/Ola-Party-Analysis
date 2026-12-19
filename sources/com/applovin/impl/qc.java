package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Function;
import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class qc {

    class a extends zo {
        a(Iterator r1) {
            super(r1);
        }

        @Override // com.applovin.impl.zo
        /* bridge */ /* synthetic */ Object a(Object r1) {
            return a((Map.Entry) r1);
        }

        Object a(Map.Entry r1) {
            return r1.getValue();
        }
    }

    private static abstract enum b extends Enum implements Function {
        public static final b a = null;
        public static final b b = null;
        private static final /* synthetic */ b[] c = null;

        final enum a extends b {
            a(String r2, int r3) {
                super(r2, r3, null);
            }

            @Override // com.applovin.exoplayer2.common.base.Function
            public /* bridge */ /* synthetic */ Object apply(Object r1) {
                return apply((Map.Entry) r1);
            }

            public Object apply(Map.Entry r1) {
                return r1.getKey();
            }
        }

        /* JADX INFO: renamed from: com.applovin.impl.qc$b$b, reason: collision with other inner class name */
        final enum C0136b extends b {
            C0136b(String r2, int r3) {
                super(r2, r3, null);
            }

            @Override // com.applovin.exoplayer2.common.base.Function
            public /* bridge */ /* synthetic */ Object apply(Object r1) {
                return apply((Map.Entry) r1);
            }

            public Object apply(Map.Entry r1) {
                return r1.getValue();
            }
        }

        static {
            a = new a("KEY", 0);
            b = new C0136b("VALUE", 1);
            c = a();
        }

        private b(String r1, int r2) {
            super(r1, r2);
        }

        /* synthetic */ b(String r1, int r2, pc r3) {
            this(r1, r2);
        }

        private static /* synthetic */ b[] a() {
            return new b[]{a, b};
        }

        public static b valueOf(String r1) {
            return (b) Enum.valueOf(b.class, r1);
        }

        public static b[] values() {
            return (b[]) c.clone();
        }
    }

    static abstract class c extends nj.b {
        c() {
        }

        abstract Map a();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public abstract boolean contains(Object r1);

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return a().isEmpty();
        }

        @Override // com.applovin.impl.nj.b, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection r2) {
            return super.removeAll((Collection) Preconditions.checkNotNull(r2));
        L5:
            return nj.a(this, r2.iterator());
        }

        @Override // com.applovin.impl.nj.b, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection r4) {
            return super.retainAll((Collection) Preconditions.checkNotNull(r4));
        L4:
            HashSet r0 = nj.a(r4.size());
            Iterator r5 = r4.iterator();
        L6:
            if (r5.hasNext() == false) goto L11;
            Object r1 = r5.next();
            if (contains(r1) == false) goto L6;
            r0.add(((Map.Entry) r1).getKey());
            goto L6
        L11:
            return a().keySet().retainAll(r0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return a().size();
        }
    }

    static class d extends nj.b {
        final Map a;

        d(Map r1) {
            this.a = (Map) Preconditions.checkNotNull(r1);
        }

        Map a() {
            return this.a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r2) {
            return a().containsKey(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return a().size();
        }
    }

    static class e extends AbstractCollection {
        final Map a;

        e(Map r1) {
            this.a = (Map) Preconditions.checkNotNull(r1);
        }

        final Map a() {
            return this.a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object r2) {
            return a().containsValue(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return qc.a(a().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object r4) {
            return super.remove(r4);
        L4:
            Iterator r0 = a().entrySet().iterator();
        L6:
            if (r0.hasNext() == false) goto L11;
            Map.Entry r1 = (Map.Entry) r0.next();
            if (Objects.equal(r4, r1.getValue()) == false) goto L6;
            a().remove(r1.getKey());
            return true;
        L11:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection r5) {
            return super.removeAll((Collection) Preconditions.checkNotNull(r5));
        L4:
            HashSet r0 = nj.a();
            Iterator r1 = a().entrySet().iterator();
        L6:
            if (r1.hasNext() == false) goto L11;
            Map.Entry r2 = (Map.Entry) r1.next();
            if (r5.contains(r2.getValue()) == false) goto L6;
            r0.add(r2.getKey());
            goto L6
        L11:
            return a().keySet().removeAll(r0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection r5) {
            return super.retainAll((Collection) Preconditions.checkNotNull(r5));
        L4:
            HashSet r0 = nj.a();
            Iterator r1 = a().entrySet().iterator();
        L6:
            if (r1.hasNext() == false) goto L11;
            Map.Entry r2 = (Map.Entry) r1.next();
            if (r5.contains(r2.getValue()) == false) goto L6;
            r0.add(r2.getKey());
            goto L6
        L11:
            return a().keySet().retainAll(r0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return a().size();
        }
    }

    static abstract class f extends AbstractMap {
        private transient Set a;
        private transient Collection b;

        f() {
        }

        abstract Set a();

        Collection b() {
            return new e(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            Set r0 = this.a;
            if (r0 != null) goto L6;
            Set r1 = a();
            this.a = r1;
            return r1;
        L6:
            return r0;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection values() {
            Collection r0 = this.b;
            if (r0 != null) goto L6;
            Collection r1 = b();
            this.b = r1;
            return r1;
        L6:
            return r0;
        }
    }

    static int a(int r1) {
        if (r1 >= 3) goto L7;
        n3.a(r1, "expectedSize");
        return r1 + 1;
    L7:
        if (r1 < 1073741824) goto L9;
        return Integer.MAX_VALUE;
    L9:
        return (int) ((r1 / 0.75f) + 1.0f);
    }

    static Function a() {
        return b.a;
    }

    static String a(Map r4) {
        StringBuilder r0 = o3.a(r4.size());
        r0.append('{');
        Iterator r5 = r4.entrySet().iterator();
        boolean r1 = true;
    L4:
        if (r5.hasNext() == false) goto L9;
        Map.Entry r2 = (Map.Entry) r5.next();
        if (r1 == true) goto L8;
        r0.append(", ");
    L8:
        r1 = false;
        r0.append(r2.getKey());
        r0.append('=');
        r0.append(r2.getValue());
        goto L4
    L9:
        r0.append('}');
        return r0.toString();
    }

    static Iterator a(Iterator r1) {
        return new a(r1);
    }

    public static Map.Entry a(Object r1, Object r2) {
        return new za(r1, r2);
    }

    static boolean a(Map r1, Object r2) {
        if (r1 != r2) goto L6;
        return true;
    L6:
        if ((r2 instanceof Map) == true) goto L8;
        return false;
    L8:
        return r1.entrySet().equals(((Map) r2).entrySet());
    }

    public static IdentityHashMap b() {
        return new IdentityHashMap();
    }

    static boolean b(Map r0, Object r1) {
        Preconditions.checkNotNull(r0);
        return r0.containsKey(r1);
    L5:
        return false;
    }

    static Function c() {
        return b.b;
    }

    static Object c(Map r0, Object r1) {
        Preconditions.checkNotNull(r0);
        return r0.get(r1);
    L5:
        return null;
    }

    static Object d(Map r0, Object r1) {
        Preconditions.checkNotNull(r0);
        return r0.remove(r1);
    L5:
        return null;
    }
}
