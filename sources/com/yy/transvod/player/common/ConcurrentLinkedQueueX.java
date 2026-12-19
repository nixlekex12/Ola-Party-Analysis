package com.yy.transvod.player.common;

import java.util.Collection;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes10.dex */
public class ConcurrentLinkedQueueX<E> extends ConcurrentLinkedQueue<E> implements IQueue<E> {
    private int elementCount;
    protected Object mLock;
    private final String tag;

    public ConcurrentLinkedQueueX() {
        this.tag = ConcurrentLinkedQueueX.class.getSimpleName();
        this.mLock = new Object();
        this.elementCount = 0;
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public boolean add(E r4) {
        boolean r5 = super.add(r4);
        if (r5 == false) goto L14;
        Object r0 = this.mLock;
        monitor-enter(r0);
        int r1 = this.elementCount;     // Catch: Throwable -> L11
        if (r1 >= Integer.MAX_VALUE) goto L9;
        this.elementCount = r1 + 1;     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L14:
        return r5;
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, com.yy.transvod.player.common.IQueue
    public boolean addAll(Collection<? extends E> r6) {
        boolean r0 = super.addAll(r6);
        if (r0 == false) goto L16;
        int r7 = r6.size();
        Object r1 = this.mLock;
        monitor-enter(r1);
        int r2 = 0;
    L7:
        if (r2 >= r7) goto L11;
        int r3 = this.elementCount;     // Catch: Throwable -> L13
        if (r3 >= Integer.MAX_VALUE) goto L11;
        this.elementCount = r3 + 1;     // Catch: Throwable -> L13
        r2 = r2 + 1;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    L11:
        monitor-exit(r1);     // Catch: Throwable -> L13
    L16:
        return r0;
    }

    @Override // com.yy.transvod.player.common.IQueue
    public int getElementCount() {
        Object r0 = this.mLock;
        monitor-enter(r0);
        int r1 = this.elementCount;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue
    public E poll() {
        E r0 = (E) super.poll();
        if (r0 == null) goto L14;
        Object r1 = this.mLock;
        monitor-enter(r1);
        int r2 = this.elementCount;     // Catch: Throwable -> L11
        if (r2 <= 0) goto L9;
        this.elementCount = r2 - 1;     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L14:
        return r0;
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractCollection, java.util.Collection, com.yy.transvod.player.common.IQueue
    public boolean remove(Object r3) {
        boolean r4 = super.remove(r3);
        if (r4 == false) goto L14;
        Object r0 = this.mLock;
        monitor-enter(r0);
        int r1 = this.elementCount;     // Catch: Throwable -> L11
        if (r1 <= 0) goto L9;
        this.elementCount = r1 - 1;     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L14:
        return r4;
    }
}
