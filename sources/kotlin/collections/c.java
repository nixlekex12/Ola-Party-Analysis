package kotlin.collections;

import kotlin.SinceKotlin;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
public abstract class c<E> extends java.util.AbstractCollection<E> implements kotlin.jvm.internal.markers.b {
    protected c() {
    }

    public abstract int a();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return a();
    }
}
