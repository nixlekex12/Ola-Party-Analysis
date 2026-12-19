package kotlin.collections;

import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public abstract class g0 implements Iterator<Integer>, kotlin.jvm.internal.markers.a {
    public g0() {
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Integer next() {
        return Integer.valueOf(nextInt());
    }

    public abstract int nextInt();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
