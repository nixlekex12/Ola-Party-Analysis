package com.hgrouter.utils;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.f;
import kotlin.jvm.internal.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class HgRouterLinkedList<E> extends ReentrantReadWriteLock implements Set<E>, f {

    @NotNull
    private final Set<E> mLinkedList;
    private final int size;

    public HgRouterLinkedList() {
        this(0, 1, null);
    }

    public HgRouterLinkedList(int r1) {
        this.size = r1;
        this.mLinkedList = new HashSet();
    }

    public /* synthetic */ HgRouterLinkedList(int r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = 16;
    L5:
        this(r1);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(E r2) {
        if (contains(r2) == false) goto L5;
    L7:
        return false;
    L5:
        if (this.mLinkedList.add(r2) == false) goto L7;
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(@NotNull Collection<? extends E> r2) {
        Intrinsics.checkNotNullParameter(r2, "collection");
        return this.mLinkedList.addAll(r2);
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.mLinkedList.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object r2) {
        return this.mLinkedList.contains(r2);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(@NotNull Collection<? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        return this.mLinkedList.containsAll(r2);
    }

    public int getSize() {
        return this.size;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.mLinkedList.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<E> iterator() {
        return this.mLinkedList.iterator();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object r2) {
        return this.mLinkedList.remove(r2);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(@NotNull Collection<? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        return this.mLinkedList.removeAll(r2);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(@NotNull Collection<? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        return this.mLinkedList.retainAll(r2);
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return q.a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public <T> T[] toArray(T[] r2) {
        Intrinsics.checkNotNullParameter(r2, "array");
        return (T[]) q.b(this, r2);
    }
}
