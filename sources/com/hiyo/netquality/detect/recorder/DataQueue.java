package com.hiyo.netquality.detect.recorder;

import java.util.LinkedList;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class DataQueue extends LinkedList<Integer> {
    private final int maxSize;

    public DataQueue(int r1) {
        this.maxSize = r1;
    }

    public void addFirst(@Nullable Integer r3) {
        if (size() != this.maxSize) goto L5;
        removeLast();
    L5:
        super.addFirst(r3);
    }

    @Override // java.util.LinkedList, java.util.Deque
    public /* bridge */ /* synthetic */ void addFirst(Object r1) {
        addFirst((Integer) r1);
    }

    public /* bridge */ boolean contains(Integer r1) {
        return super.contains(r1);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ boolean contains(Object r2) {
        if ((r2 instanceof Integer) == true) goto L7;
        return false;
    L7:
        return contains((Integer) r2);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(Integer r1) {
        return super.indexOf(r1);
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object r2) {
        if ((r2 instanceof Integer) == true) goto L7;
        return -1;
    L7:
        return indexOf((Integer) r2);
    }

    public /* bridge */ int lastIndexOf(Integer r1) {
        return super.lastIndexOf(r1);
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object r2) {
        if ((r2 instanceof Integer) == true) goto L7;
        return -1;
    L7:
        return lastIndexOf((Integer) r2);
    }

    @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final /* bridge */ Integer remove(int r1) {
        return removeAt(r1);
    }

    public /* bridge */ boolean remove(Integer r1) {
        return super.remove(r1);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ boolean remove(Object r2) {
        if (r2 != null) goto L4;
        boolean r0 = true;
    L5:
        if (r0 == true) goto L9;
        return false;
    L9:
        return remove((Integer) r2);
    L4:
        r0 = r2 instanceof Integer;
        goto L5
    }

    public /* bridge */ Integer removeAt(int r1) {
        return (Integer) super.remove(r1);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ int size() {
        return getSize();
    }
}
