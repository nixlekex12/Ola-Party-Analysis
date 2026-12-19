package com.squareup.wire.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.d;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class MutableOnWriteList<T> extends d<T> implements RandomAccess, Serializable {
    private final List<T> immutableList;

    @NotNull
    private List<? extends T> mutableList;

    /* JADX WARN: Multi-variable type inference failed */
    public MutableOnWriteList(@NotNull List<? extends T> r2) {
        Intrinsics.g(r2, "immutableList");
        this.immutableList = r2;
        this.mutableList = r2;
    }

    private final Object writeReplace() throws ObjectStreamException {
        return new ArrayList(this.mutableList);
    }

    @Override // kotlin.collections.d, java.util.AbstractList, java.util.List
    public void add(int r3, T r4) {
        if (this.mutableList != this.immutableList) goto L5;
        this.mutableList = new ArrayList(this.immutableList);
    L5:
        List<? extends T> r0 = this.mutableList;
        if (r0 == null) goto L10;
        ((ArrayList) r0).add(r3, r4);
        return;
    L10:
        throw new TypeCastException("null cannot be cast to non-null type java.util.ArrayList<T>");
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int r2) {
        return this.mutableList.get(r2);
    }

    @NotNull
    public final List<T> getMutableList$wire_runtime() {
        return this.mutableList;
    }

    @Override // kotlin.collections.d
    public int getSize() {
        return this.mutableList.size();
    }

    @Override // kotlin.collections.d
    public T removeAt(int r3) {
        if (this.mutableList != this.immutableList) goto L5;
        this.mutableList = new ArrayList(this.immutableList);
    L5:
        List<? extends T> r0 = this.mutableList;
        if (r0 == null) goto L10;
        return (T) ((ArrayList) r0).remove(r3);
    L10:
        throw new TypeCastException("null cannot be cast to non-null type java.util.ArrayList<T>");
    }

    @Override // kotlin.collections.d, java.util.AbstractList, java.util.List
    public T set(int r3, T r4) {
        if (this.mutableList != this.immutableList) goto L5;
        this.mutableList = new ArrayList(this.immutableList);
    L5:
        List<? extends T> r0 = this.mutableList;
        if (r0 == null) goto L10;
        return (T) ((ArrayList) r0).set(r3, r4);
    L10:
        throw new TypeCastException("null cannot be cast to non-null type java.util.ArrayList<T>");
    }

    public final void setMutableList$wire_runtime(@NotNull List<? extends T> r2) {
        Intrinsics.g(r2, "<set-?>");
        this.mutableList = r2;
    }
}
