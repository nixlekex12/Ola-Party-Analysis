package kotlin.collections;

import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public abstract class p implements Iterator<Byte>, kotlin.jvm.internal.markers.a {
    public p() {
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Byte next() {
        return Byte.valueOf(nextByte());
    }

    public abstract byte nextByte();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
