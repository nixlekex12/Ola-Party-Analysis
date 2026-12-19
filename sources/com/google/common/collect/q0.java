package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class q0 {
    static <T> T[] a(Object[] r0, int r1, int r2, T[] r3) {
        return (T[]) Arrays.copyOfRange(r0, r1, r2, r3.getClass());
    }

    static <T> T[] b(T[] r0, int r1) {
        return (T[]) ((Object[]) Array.newInstance(r0.getClass().getComponentType(), r1));
    }

    static <K, V> Map<K, V> c(int r0) {
        return CompactHashMap.createWithExpectedSize(r0);
    }

    static <E> Set<E> d(int r0) {
        return CompactHashSet.createWithExpectedSize(r0);
    }

    static <K, V> Map<K, V> e(int r0) {
        return CompactLinkedHashMap.createWithExpectedSize(r0);
    }

    static <E> Set<E> f(int r0) {
        return CompactLinkedHashSet.createWithExpectedSize(r0);
    }

    static <E> Set<E> g() {
        return CompactHashSet.create();
    }

    static <K, V> Map<K, V> h() {
        return CompactHashMap.create();
    }

    static MapMaker i(MapMaker r0) {
        return r0.l();
    }
}
