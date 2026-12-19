package com.google.android.datatransport.runtime.util;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.google.android.datatransport.Priority;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class PriorityMapping {
    private static HashMap<Priority, Integer> PRIORITY_INT_MAP;
    private static SparseArray<Priority> PRIORITY_MAP;

    static {
        PRIORITY_MAP = new SparseArray();
        HashMap<Priority, Integer> r0 = new HashMap();
        PRIORITY_INT_MAP = r0;
        r0.put(Priority.DEFAULT, 0);
        PRIORITY_INT_MAP.put(Priority.VERY_LOW, 1);
        PRIORITY_INT_MAP.put(Priority.HIGHEST, 2);
        Iterator<Priority> r1 = PRIORITY_INT_MAP.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        Priority r2 = r1.next();
        PRIORITY_MAP.append(PRIORITY_INT_MAP.get(r2).intValue(), r2);
        goto L4
    }

    public PriorityMapping() {
    }

    public static int toInt(@NonNull Priority r3) {
        Integer r0 = PRIORITY_INT_MAP.get(r3);
        if (r0 == null) goto L7;
        return r0.intValue();
    L7:
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + r3);
    }

    @NonNull
    public static Priority valueOf(int r3) {
        Priority r0 = PRIORITY_MAP.get(r3);
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalArgumentException("Unknown Priority for value " + r3);
    }
}
