package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class a<K, V> extends h<K, V> implements Map<K, V> {

    @Nullable
    g<K, V> i;

    /* JADX INFO: renamed from: androidx.collection.a$a, reason: collision with other inner class name */
    class C0028a extends g<K, V> {
        final /* synthetic */ a d;

        C0028a(a r1) {
            this.d = r1;
        }

        @Override // androidx.collection.g
        protected void a() {
            this.d.clear();
        }

        @Override // androidx.collection.g
        protected Object b(int r2, int r3) {
            return this.d.b[(r2 << 1) + r3];
        }

        @Override // androidx.collection.g
        protected Map<K, V> c() {
            return this.d;
        }

        @Override // androidx.collection.g
        protected int d() {
            return this.d.c;
        }

        @Override // androidx.collection.g
        protected int e(Object r2) {
            return this.d.i(r2);
        }

        @Override // androidx.collection.g
        protected int f(Object r2) {
            return this.d.k(r2);
        }

        @Override // androidx.collection.g
        protected void g(K r2, V r3) {
            this.d.put(r2, r3);
        }

        @Override // androidx.collection.g
        protected void h(int r2) {
            this.d.n(r2);
        }

        @Override // androidx.collection.g
        protected V i(int r2, V r3) {
            return this.d.o(r2, r3);
        }
    }

    public a() {
    }

    public a(int r1) {
        super(r1);
    }

    public a(h r1) {
        super(r1);
    }

    private g<K, V> q() {
        if (this.i != null) goto L6;
        this.i = new C0028a(this);
    L6:
        return this.i;
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return q().l();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return q().m();
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> r3) {
        f(this.c + r3.size());
        Iterator<Map.Entry<? extends K, ? extends V>> r4 = r3.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry<? extends K, ? extends V> r0 = r4.next();
        put(r0.getKey(), r0.getValue());
        goto L4
    }

    public boolean r(@NonNull Collection<?> r1) {
        return g.p(this, r1);
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return q().n();
    }
}
