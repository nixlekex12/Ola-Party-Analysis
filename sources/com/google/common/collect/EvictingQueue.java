package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
@Beta
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class EvictingQueue<E> extends a0<E> implements Serializable {
    private static final long serialVersionUID = 0;
    private final Queue<E> delegate;

    @VisibleForTesting
    final int maxSize;

    private EvictingQueue(int r3) {
        if (r3 < 0) goto L5;
        boolean r0 = true;
    L6:
        com.google.common.base.o.f(r0, "maxSize (%s) must >= 0", r3);
        this.delegate = new ArrayDeque(r3);
        this.maxSize = r3;
        return;
    L5:
        r0 = false;
        goto L6
    }

    public static <E> EvictingQueue<E> create(int r1) {
        return new EvictingQueue(r1);
    }

    @Override // com.google.common.collect.s, java.util.Collection, java.util.Queue
    @CanIgnoreReturnValue
    public boolean add(E r4) {
        com.google.common.base.o.p(r4);
        if (this.maxSize != 0) goto L6;
        return true;
    L6:
        if (size() != this.maxSize) goto L8;
        this.delegate.remove();
    L8:
        this.delegate.add(r4);
        return true;
    }

    @Override // com.google.common.collect.s, java.util.Collection
    @CanIgnoreReturnValue
    public boolean addAll(Collection<? extends E> r3) {
        int r0 = r3.size();
        if (r0 < this.maxSize) goto L7;
        clear();
        return g0.a(this, g0.j(r3, r0 - this.maxSize));
    L7:
        return standardAddAll(r3);
    }

    @Override // com.google.common.collect.a0, com.google.common.collect.s, com.google.common.collect.z
    protected /* bridge */ /* synthetic */ Object delegate() {
        return delegate();
    }

    @Override // com.google.common.collect.a0, com.google.common.collect.s, com.google.common.collect.z
    protected /* bridge */ /* synthetic */ Collection delegate() {
        return delegate();
    }

    @Override // com.google.common.collect.a0, com.google.common.collect.s, com.google.common.collect.z
    protected Queue<E> delegate() {
        return this.delegate;
    }

    @Override // com.google.common.collect.a0, java.util.Queue
    @CanIgnoreReturnValue
    public boolean offer(E r1) {
        return add(r1);
    }

    public int remainingCapacity() {
        return this.maxSize - size();
    }

    @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return super.toArray();
    }
}
