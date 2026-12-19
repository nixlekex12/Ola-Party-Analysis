package com.google.android.gms.common.data;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import org.jsoup.helper.ChangeNotifyingArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class FreezableUtils {
    public FreezableUtils() {
    }

    @NonNull
    public static <T, E extends Freezable<T>> ArrayList<T> freeze(@NonNull ArrayList<E> r4) {
        ChangeNotifyingArrayList r0 = (ArrayList<T>) new ArrayList(r4.size());
        int r1 = r4.size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r0.add(r4.get(r2).freeze());
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }

    @NonNull
    public static <T, E extends Freezable<T>> ArrayList<T> freeze(@NonNull E[] r3) {
        ChangeNotifyingArrayList r0 = (ArrayList<T>) new ArrayList(r3.length);
        int r1 = 0;
    L4:
        if (r1 >= r3.length) goto L6;
        r0.add(r3[r1].freeze());
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    @NonNull
    public static <T, E extends Freezable<T>> ArrayList<T> freezeIterable(@NonNull Iterable<E> r2) {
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
