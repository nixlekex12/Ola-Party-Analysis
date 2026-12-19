package com.bumptech.glide.load.engine.bitmap_recycle;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.bitmap_recycle.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class g<K extends l, V> {
    private final a<K, V> a;
    private final Map<K, a<K, V>> b;

    private static class a<K, V> {
        final K a;
        private List<V> b;
        a<K, V> c;
        a<K, V> d;

        a() {
            this(null);
        }

        a(K r1) {
            this.d = this;
            this.c = this;
            this.a = r1;
        }

        public void a(V r2) {
            if (this.b != null) goto L5;
            this.b = new ArrayList();
        L5:
            this.b.add(r2);
        }

        @Nullable
        public synchronized V b() {
            monitor-enter(this);
            int r0 = c();     // Catch: Throwable -> L10
            if (r0 <= 0) goto L7;
            V r1 = this.b.remove(r0 - 1);     // Catch: Throwable -> L10
        L8:
            monitor-exit(this);
            return r1;
        L7:
            r1 = null;
        L10:
            th = move-exception;
            throw th;
        }

        public int c() {
            List<V> r0 = this.b;
            if (r0 != null) goto L7;
            return 0;
        L7:
            return r0.size();
        }
    }

    g() {
        this.a = new a();
        this.b = new HashMap();
    }

    private void b(a<K, V> r2) {
        e(r2);
        a<K, V> r0 = this.a;
        r2.d = r0;
        r2.c = r0.c;
        g(r2);
    }

    private void c(a<K, V> r3) {
        e(r3);
        a<K, V> r0 = this.a;
        r3.d = r0.d;
        r3.c = r0;
        g(r3);
    }

    private static <K, V> void e(a<K, V> r2) {
        a<K, V> r0 = r2.d;
        r0.c = r2.c;
        r2.c.d = r0;
    }

    private static <K, V> void g(a<K, V> r1) {
        r1.c.d = r1;
        r1.d.c = r1;
    }

    @Nullable
    public V a(K r3) {
        a<K, V> r0 = this.b.get(r3);
        if (r0 != null) goto L5;
        r0 = new a(r3);
        this.b.put(r3, r0);
    L6:
        b(r0);
        return r0.b();
    L5:
        r3.a();
        goto L6
    }

    public void d(K r3, V r4) {
        a<K, V> r0 = this.b.get(r3);
        if (r0 != null) goto L5;
        r0 = new a(r3);
        c(r0);
        this.b.put(r3, r0);
    L6:
        r0.a(r4);
        return;
    L5:
        r3.a();
        goto L6
    }

    @Nullable
    public V f() {
        a r0 = this.a;
    L3:
        r0 = r0.d;
        if (r0.equals(this.a) == true) goto L9;
        V r1 = (V) r0.b();
        if (r1 != null) goto L7;
        e(r0);
        this.b.remove(r0.a);
        ((l) r0.a).a();
        goto L3
    L7:
        return r1;
    L9:
        return null;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("GroupedLinkedMap( ");
        a r1 = this.a.c;
        boolean r2 = false;
    L4:
        if (r1.equals(this.a) == true) goto L6;
        r2 = true;
        r0.append('{');
        r0.append(r1.a);
        r0.append(':');
        r0.append(r1.c());
        r0.append("}, ");
        r1 = r1.c;
        goto L4
    L6:
        if (r2 == false) goto L8;
        r0.delete(r0.length() - 2, r0.length());
    L8:
        r0.append(" )");
        return r0.toString();
    }
}
