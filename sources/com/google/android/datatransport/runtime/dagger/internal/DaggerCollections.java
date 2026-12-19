package com.google.android.datatransport.runtime.dagger.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class DaggerCollections {
    private DaggerCollections() {
    }

    private static int calculateInitialCapacity(int r1) {
        if (r1 >= 3) goto L7;
        return r1 + 1;
    L7:
        if (r1 < 1073741824) goto L9;
        return Integer.MAX_VALUE;
    L9:
        return (int) ((r1 / 0.75f) + 1.0f);
    }

    public static boolean hasDuplicates(List<?> r3) {
        if (r3.size() >= 2) goto L5;
        return false;
    L5:
        HashSet r0 = new HashSet(r3);
        if (r3.size() == r0.size()) goto L9;
        return true;
    L9:
        return false;
    }

    static <T> HashSet<T> newHashSetWithExpectedSize(int r1) {
        return new HashSet(calculateInitialCapacity(r1));
    }

    public static <K, V> LinkedHashMap<K, V> newLinkedHashMapWithExpectedSize(int r1) {
        return new LinkedHashMap(calculateInitialCapacity(r1));
    }

    public static <T> List<T> presizedList(int r1) {
        if (r1 != 0) goto L6;
        return Collections.emptyList();
    L6:
        return new ArrayList(r1);
    }
}
