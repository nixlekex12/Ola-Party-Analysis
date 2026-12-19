package com.bumptech.glide.util;

/* JADX INFO: loaded from: classes.dex */
public final class b<K, V> extends androidx.collection.a<K, V> {
    private int j;

    public b() {
    }

    @Override // androidx.collection.h, java.util.Map
    public void clear() {
        this.j = 0;
        super.clear();
    }

    @Override // androidx.collection.h, java.util.Map
    public int hashCode() {
        if (this.j != 0) goto L6;
        this.j = super.hashCode();
    L6:
        return this.j;
    }

    @Override // androidx.collection.h
    public void m(androidx.collection.h<? extends K, ? extends V> r2) {
        this.j = 0;
        super.m(r2);
    }

    @Override // androidx.collection.h
    public V n(int r2) {
        this.j = 0;
        return (V) super.n(r2);
    }

    @Override // androidx.collection.h
    public V o(int r2, V r3) {
        this.j = 0;
        return (V) super.o(r2, r3);
    }

    @Override // androidx.collection.h, java.util.Map
    public V put(K r2, V r3) {
        this.j = 0;
        return (V) super.put(r2, r3);
    }
}
