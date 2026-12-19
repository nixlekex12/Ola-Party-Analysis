package androidx.arch.core.internal;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class a<K, V> extends b<K, V> {
    private HashMap<K, b.c<K, V>> f;

    public a() {
        this.f = new HashMap();
    }

    @Override // androidx.arch.core.internal.b
    protected b.c<K, V> b(K r2) {
        return this.f.get(r2);
    }

    public boolean contains(K r2) {
        return this.f.containsKey(r2);
    }

    @Override // androidx.arch.core.internal.b
    public V f(@NonNull K r2, @NonNull V r3) {
        b.c<K, V> r0 = b(r2);
        if (r0 != null) goto L5;
        this.f.put(r2, e(r2, r3));
        return null;
    L5:
        return r0.b;
    }

    @Override // androidx.arch.core.internal.b
    public V g(@NonNull K r3) {
        V r0 = (V) super.g(r3);
        this.f.remove(r3);
        return r0;
    }

    public Map.Entry<K, V> h(K r2) {
        if (contains(r2) == true) goto L5;
        return null;
    L5:
        return this.f.get(r2).d;
    }
}
