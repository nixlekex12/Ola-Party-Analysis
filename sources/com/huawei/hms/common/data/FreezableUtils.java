package com.huawei.hms.common.data;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.jsoup.helper.ChangeNotifyingArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class FreezableUtils {
    public FreezableUtils() {
    }

    public static <T, E extends Freezable<T>> ArrayList<T> freeze(ArrayList<E> r0) {
        return freezeIterable(r0);
    }

    public static <T, E extends Freezable<T>> ArrayList<T> freeze(E[] r0) {
        return freezeIterable(Arrays.asList(r0));
    }

    public static <T, E extends Freezable<T>> ArrayList<T> freezeIterable(Iterable<E> r2) {
        ChangeNotifyingArrayList r0 = (ArrayList<T>) new ArrayList();
        Iterator<E> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r0.add(r3.next().freeze());
        goto L4
    L6:
        return r0;
    }
}
