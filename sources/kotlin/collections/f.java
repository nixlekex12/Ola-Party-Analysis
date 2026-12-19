package kotlin.collections;

import java.util.AbstractSet;
import kotlin.SinceKotlin;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
public abstract class f<E> extends AbstractSet<E> implements kotlin.jvm.internal.markers.f {
    protected f() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean add(E r1);

    public abstract int getSize();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return getSize();
    }
}
