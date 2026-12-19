package kotlin.collections;

import java.util.AbstractList;
import kotlin.SinceKotlin;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
public abstract class d<E> extends AbstractList<E> implements kotlin.jvm.internal.markers.d {
    protected d() {
    }

    @Override // java.util.AbstractList, java.util.List
    public abstract void add(int r1, E r2);

    public abstract int getSize();

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ E remove(int r1) {
        return removeAt(r1);
    }

    public abstract E removeAt(int r1);

    @Override // java.util.AbstractList, java.util.List
    public abstract E set(int r1, E r2);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }
}
