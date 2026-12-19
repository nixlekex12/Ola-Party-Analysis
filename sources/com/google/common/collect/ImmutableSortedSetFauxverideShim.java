package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.DoNotCall;

/* JADX INFO: loaded from: classes2.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
abstract class ImmutableSortedSetFauxverideShim<E> extends ImmutableSet<E> {
    ImmutableSortedSetFauxverideShim() {
    }

    @DoNotCall
    @Deprecated
    public static <E> ImmutableSortedSet.a<E> builder() {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public static <E> ImmutableSortedSet.a<E> builderWithExpectedSize(int r0) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public static <E> ImmutableSortedSet<E> copyOf(E[] r0) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public static <E> ImmutableSortedSet<E> of(E r0) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public static <E> ImmutableSortedSet<E> of(E r0, E r1) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public static <E> ImmutableSortedSet<E> of(E r0, E r1, E r2) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public static <E> ImmutableSortedSet<E> of(E r0, E r1, E r2, E r3) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public static <E> ImmutableSortedSet<E> of(E r0, E r1, E r2, E r3, E r4) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public static <E> ImmutableSortedSet<E> of(E r0, E r1, E r2, E r3, E r4, E r5, E... r6) {
        throw new UnsupportedOperationException();
    }
}
