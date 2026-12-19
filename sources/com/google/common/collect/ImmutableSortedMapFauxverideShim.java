package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.DoNotCall;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
abstract class ImmutableSortedMapFauxverideShim<K, V> extends ImmutableMap<K, V> {
    ImmutableSortedMapFauxverideShim() {
    }

    @DoNotCall
    @Deprecated
    public static <K, V> ImmutableSortedMap.b<K, V> builder() {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public static <K, V> ImmutableSortedMap.b<K, V> builderWithExpectedSize(int r0) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public static <K, V> ImmutableSortedMap<K, V> of(K r0, V r1) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public static <K, V> ImmutableSortedMap<K, V> of(K r0, V r1, K r2, V r3) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public static <K, V> ImmutableSortedMap<K, V> of(K r0, V r1, K r2, V r3, K r4, V r5) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public static <K, V> ImmutableSortedMap<K, V> of(K r0, V r1, K r2, V r3, K r4, V r5, K r6, V r7) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public static <K, V> ImmutableSortedMap<K, V> of(K r0, V r1, K r2, V r3, K r4, V r5, K r6, V r7, K r8, V r9) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public static <K, V> ImmutableSortedMap<K, V> of(K r0, V r1, K r2, V r3, K r4, V r5, K r6, V r7, K r8, V r9, K r10, V r11) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public static <K, V> ImmutableSortedMap<K, V> of(K r0, V r1, K r2, V r3, K r4, V r5, K r6, V r7, K r8, V r9, K r10, V r11, K r12, V r13) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public static <K, V> ImmutableSortedMap<K, V> of(K r0, V r1, K r2, V r3, K r4, V r5, K r6, V r7, K r8, V r9, K r10, V r11, K r12, V r13, K r14, V r15) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public static <K, V> ImmutableSortedMap<K, V> of(K r1, V r2, K r3, V r4, K r5, V r6, K r7, V r8, K r9, V r10, K r11, V r12, K r13, V r14, K r15, V r16, K r17, V r18) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public static <K, V> ImmutableSortedMap<K, V> of(K r1, V r2, K r3, V r4, K r5, V r6, K r7, V r8, K r9, V r10, K r11, V r12, K r13, V r14, K r15, V r16, K r17, V r18, K r19, V r20) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public static <K, V> ImmutableSortedMap<K, V> ofEntries(Map.Entry<? extends K, ? extends V>... r0) {
        throw new UnsupportedOperationException();
    }
}
