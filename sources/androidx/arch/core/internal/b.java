package androidx.arch.core.internal;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class b<K, V> implements Iterable<Map.Entry<K, V>> {
    c<K, V> a;
    private c<K, V> b;
    private WeakHashMap<f<K, V>, Boolean> c;
    private int d;

    static class a<K, V> extends e<K, V> {
        a(c<K, V> r1, c<K, V> r2) {
            super(r1, r2);
        }

        @Override // androidx.arch.core.internal.b.e
        c<K, V> b(c<K, V> r1) {
            return r1.d;
        }

        @Override // androidx.arch.core.internal.b.e
        c<K, V> c(c<K, V> r1) {
            return r1.c;
        }
    }

    /* JADX INFO: renamed from: androidx.arch.core.internal.b$b, reason: collision with other inner class name */
    private static class C0025b<K, V> extends e<K, V> {
        C0025b(c<K, V> r1, c<K, V> r2) {
            super(r1, r2);
        }

        @Override // androidx.arch.core.internal.b.e
        c<K, V> b(c<K, V> r1) {
            return r1.c;
        }

        @Override // androidx.arch.core.internal.b.e
        c<K, V> c(c<K, V> r1) {
            return r1.d;
        }
    }

    static class c<K, V> implements Map.Entry<K, V> {

        @NonNull
        final K a;

        @NonNull
        final V b;
        c<K, V> c;
        c<K, V> d;

        c(@NonNull K r1, @NonNull V r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof c) == true) goto L8;
            return false;
        L8:
            c r6 = (c) r5;
            if (this.a.equals(r6.a) == true) goto L11;
        L13:
            return false;
        L11:
            if (this.b.equals(r6.b) == false) goto L13;
            return true;
        }

        @Override // java.util.Map.Entry
        @NonNull
        public K getKey() {
            return this.a;
        }

        @Override // java.util.Map.Entry
        @NonNull
        public V getValue() {
            return this.b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.a.hashCode() ^ this.b.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V r2) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.a + ContainerUtils.KEY_VALUE_DELIMITER + this.b;
        }
    }

    private class d implements Iterator<Map.Entry<K, V>>, f<K, V> {
        private c<K, V> a;
        private boolean b;
        final /* synthetic */ b c;

        d(b r1) {
            this.c = r1;
            this.b = true;
        }

        @Override // androidx.arch.core.internal.b.f
        public void a(@NonNull c<K, V> r2) {
            c<K, V> r0 = this.a;
            if (r2 != r0) goto L10;
            c<K, V> r3 = r0.d;
            this.a = r3;
            if (r3 != null) goto L7;
            boolean r4 = true;
        L8:
            this.b = r4;
            return;
        L7:
            r4 = false;
            goto L8
        }

        public Map.Entry<K, V> b() {
            if (this.b == false) goto L6;
            this.b = false;
            c<K, V> r0 = this.c.a;
        L5:
            this.a = r0;
            return this.a;
        L6:
            c<K, V> r1 = this.a;
            if (r1 == null) goto L9;
            r0 = r1.c;
            goto L5
        L9:
            r0 = null;
            goto L5
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b == true) goto L5;
            c<K, V> r0 = this.a;
            if (r0 != null) goto L12;
        L14:
            return false;
        L12:
            if (r0.c == null) goto L14;
            return true;
        L5:
            if (this.c.a != null) goto L16;
            return false;
        L16:
            return true;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return b();
        }
    }

    private static abstract class e<K, V> implements Iterator<Map.Entry<K, V>>, f<K, V> {
        c<K, V> a;
        c<K, V> b;

        e(c<K, V> r1, c<K, V> r2) {
            this.a = r2;
            this.b = r1;
        }

        private c<K, V> e() {
            c<K, V> r0 = this.b;
            c<K, V> r1 = this.a;
            if (r0 == r1) goto L8;
            if (r1 != null) goto L7;
            return null;
        L7:
            return c(r0);
        L8:
            return null;
        }

        @Override // androidx.arch.core.internal.b.f
        public void a(@NonNull c<K, V> r2) {
            if (this.a == r2) goto L5;
        L7:
            c<K, V> r0 = this.a;
            if (r0 != r2) goto L11;
            this.a = b(r0);
        L11:
            if (this.b != r2) goto L14;
            this.b = e();
            return;
        L14:
            return;
        L5:
            if (r2 != this.b) goto L7;
            this.b = null;
            this.a = null;
            goto L7
        }

        abstract c<K, V> b(c<K, V> r1);

        abstract c<K, V> c(c<K, V> r1);

        public Map.Entry<K, V> d() {
            c<K, V> r0 = this.b;
            this.b = e();
            return r0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b == null) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return d();
        }
    }

    interface f<K, V> {
        void a(@NonNull c<K, V> r1);
    }

    public b() {
        this.c = new WeakHashMap();
        this.d = 0;
    }

    public Map.Entry<K, V> a() {
        return this.a;
    }

    protected c<K, V> b(K r3) {
        c<K, V> r0 = this.a;
    L3:
        if (r0 == null) goto L8;
        if (r0.a.equals(r3) == true) goto L8;
        r0 = r0.c;
    L8:
        return r0;
    }

    public b<K, V>.d c() {
        b<K, V>.d r0 = new d(this);
        this.c.put(r0, Boolean.FALSE);
        return r0;
    }

    public Map.Entry<K, V> d() {
        return this.b;
    }

    public Iterator<Map.Entry<K, V>> descendingIterator() {
        C0025b r0 = new C0025b(this.b, this.a);
        this.c.put(r0, Boolean.FALSE);
        return r0;
    }

    protected c<K, V> e(@NonNull K r2, @NonNull V r3) {
        c<K, V> r0 = new c(r2, r3);
        this.d++;
        c<K, V> r4 = this.b;
        if (r4 != null) goto L7;
        this.a = r0;
    L5:
        this.b = r0;
        return r0;
    L7:
        r4.c = r0;
        r0.d = r4;
        goto L5
    }

    public boolean equals(Object r6) {
        if (r6 != this) goto L6;
        return true;
    L6:
        if ((r6 instanceof b) == true) goto L8;
        return false;
    L8:
        b r7 = (b) r6;
        if (size() == r7.size()) goto L11;
        return false;
    L11:
        Iterator<Map.Entry<K, V>> r1 = iterator();
        Iterator<Map.Entry<K, V>> r8 = r7.iterator();
    L13:
        if (r1.hasNext() == false) goto L24;
        if (r8.hasNext() == false) goto L24;
        Map.Entry<K, V> r3 = r1.next();
        Map.Entry<K, V> r4 = r8.next();
        if (r3 != null) goto L19;
        if (r4 == null) goto L19;
    L22:
        return false;
    L19:
        if (r3 == null) goto L13;
        if (r3.equals(r4) == true) goto L13;
    L24:
        if (r1.hasNext() == false) goto L26;
    L28:
        return false;
    L26:
        if (r8.hasNext() == true) goto L28;
        return true;
    }

    public V f(@NonNull K r2, @NonNull V r3) {
        c<K, V> r0 = b(r2);
        if (r0 != null) goto L5;
        e(r2, r3);
        return null;
    L5:
        return r0.b;
    }

    public V g(@NonNull K r4) {
        c<K, V> r5 = b(r4);
        if (r5 != null) goto L5;
        return null;
    L5:
        this.d--;
        if (this.c.isEmpty() == true) goto L11;
        Iterator<f<K, V>> r1 = this.c.keySet().iterator();
    L9:
        if (r1.hasNext() == false) goto L11;
        r1.next().a(r5);
    L11:
        c<K, V> r2 = r5.d;
        c<K, V> r3 = r5.c;
        if (r2 == null) goto L14;
        r2.c = r3;
    L15:
        c<K, V> r6 = r5.c;
        if (r6 == null) goto L18;
        r6.d = r2;
    L19:
        r5.c = null;
        r5.d = null;
        return r5.b;
    L18:
        this.b = r2;
        goto L19
    L14:
        this.a = r3;
        goto L15
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> r0 = iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L6;
        r1 = r1 + r0.next().hashCode();
        goto L4
    L6:
        return r1;
    }

    @Override // java.lang.Iterable
    @NonNull
    public Iterator<Map.Entry<K, V>> iterator() {
        a r0 = new a(this.a, this.b);
        this.c.put(r0, Boolean.FALSE);
        return r0;
    }

    public int size() {
        return this.d;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("[");
        Iterator<Map.Entry<K, V>> r1 = iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        r0.append(r1.next().toString());
        if (r1.hasNext() == false) goto L4;
        r0.append(", ");
        goto L4
    L8:
        r0.append("]");
        return r0.toString();
    }
}
