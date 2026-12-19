package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.DoNotCall;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class i1<E> extends h1<E> implements ListIterator<E> {
    protected i1() {
    }

    @Override // java.util.ListIterator
    @DoNotCall
    @Deprecated
    public final void add(@ParametricNullness E r1) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    @DoNotCall
    @Deprecated
    public final void set(@ParametricNullness E r1) {
        throw new UnsupportedOperationException();
    }
}
