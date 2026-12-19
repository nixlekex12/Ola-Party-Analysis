package kotlin.collections;

import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public abstract class w0 implements Iterator<Short>, kotlin.jvm.internal.markers.a {
    public w0() {
    }

    public abstract short a();

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Short next() {
        return Short.valueOf(a());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
